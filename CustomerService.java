package main.java.com.shop.service;

import main.java.com.shop.model.Customer;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class CustomerService {
    private static final String FILE_PATH = "data/customers.txt";
    private List<Customer> customers;

    public CustomerService() {
        this.customers = new ArrayList<>();
        loadCustomers();
    }

    // Tải dữ liệu khách hàng từ file
    private void loadCustomers() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
                return;
            }

            List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));
            customers = lines.stream()
                    .map(Customer::fromString)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            System.err.println("Lỗi khi đọc file: " + e.getMessage());
        }
    }

    // Lưu dữ liệu khách hàng vào file
    private void saveCustomers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Customer customer : customers) {
                writer.write(customer.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }

    /**
     * Đăng ký khách hàng mới
     * @param customer Đối tượng khách hàng cần đăng ký
     * @return true nếu đăng ký thành công, false nếu CustomerID đã tồn tại
     */
    public boolean registerCustomer(Customer customer) {
        if (customer == null || customer.getCustomerID() == null) {
            System.err.println("Thông tin khách hàng không hợp lệ!");
            return false;
        }

        // Kiểm tra CustomerID đã tồn tại chưa
        if (findCustomerById(customer.getCustomerID()) != null) {
            System.err.println("Mã khách hàng đã tồn tại: " + customer.getCustomerID());
            return false;
        }

        customers.add(customer);
        saveCustomers();
        System.out.println("Đăng ký khách hàng thành công: " + customer.getName());
        return true;
    }

    /**
     * Sửa thông tin khách hàng
     * @param customerId Mã khách hàng cần sửa
     * @param updatedCustomer Thông tin khách hàng mới
     * @return true nếu cập nhật thành công, false nếu không tìm thấy khách hàng
     */
    public boolean updateCustomer(String customerId, Customer updatedCustomer) {
        if (customerId == null || updatedCustomer == null) {
            System.err.println("Thông tin không hợp lệ!");
            return false;
        }

        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerID().equals(customerId)) {
                // Giữ nguyên CustomerID
                updatedCustomer.setCustomerID(customerId);
                customers.set(i, updatedCustomer);
                saveCustomers();
                System.out.println("Cập nhật thông tin khách hàng thành công: " + customerId);
                return true;
            }
        }

        System.err.println("Không tìm thấy khách hàng với mã: " + customerId);
        return false;
    }

    /**
     * Xóa khách hàng
     * @param customerId Mã khách hàng cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy khách hàng
     */
    public boolean deleteCustomer(String customerId) {
        if (customerId == null) {
            System.err.println("Mã khách hàng không hợp lệ!");
            return false;
        }

        boolean removed = customers.removeIf(c -> c.getCustomerID().equals(customerId));

        if (removed) {
            saveCustomers();
            System.out.println("Xóa khách hàng thành công: " + customerId);
            return true;
        }

        System.err.println("Không tìm thấy khách hàng với mã: " + customerId);
        return false;
    }

    /**
     * Tìm khách hàng theo ID
     * @param customerId Mã khách hàng
     * @return Đối tượng Customer hoặc null nếu không tìm thấy
     */
    public Customer findCustomerById(String customerId) {
        return customers.stream()
                .filter(c -> c.getCustomerID().equals(customerId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Tìm kiếm khách hàng theo tên (hỗ trợ tìm kiếm gần đúng)
     * @param name Tên khách hàng
     * @return Danh sách khách hàng phù hợp
     */
    public List<Customer> findCustomersByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String searchName = name.toLowerCase().trim();
        return customers.stream()
                .filter(c -> c.getName().toLowerCase().contains(searchName))
                .collect(Collectors.toList());
    }

    /**
     * Tìm kiếm khách hàng theo số điện thoại
     * @param phone Số điện thoại
     * @return Đối tượng Customer hoặc null nếu không tìm thấy
     */
    public Customer findCustomerByPhone(String phone) {
        return customers.stream()
                .filter(c -> c.getPhone().equals(phone))
                .findFirst()
                .orElse(null);
    }

    /**
     * Lấy tất cả khách hàng
     * @return Danh sách tất cả khách hàng
     */
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }

    /**
     * Lấy danh sách khách hàng theo loại
     * @param customerType Loại khách hàng (VIP, Regular, etc.)
     * @return Danh sách khách hàng theo loại
     */
    public List<Customer> getCustomersByType(String customerType) {
        return customers.stream()
                .filter(c -> c.getCustomerType().equalsIgnoreCase(customerType))
                .collect(Collectors.toList());
    }

    /**
     * Lấy danh sách khách hàng theo trạng thái
     * @param status Trạng thái (Active, Inactive, etc.)
     * @return Danh sách khách hàng theo trạng thái
     */
    public List<Customer> getCustomersByStatus(String status) {
        return customers.stream()
                .filter(c -> c.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    /**
     * Cập nhật điểm tích lũy cho khách hàng
     * @param customerId Mã khách hàng
     * @param points Số điểm cần cộng thêm
     * @return true nếu cập nhật thành công
     */
    public boolean addPoints(String customerId, double points) {
        Customer customer = findCustomerById(customerId);
        if (customer != null) {
            customer.setPoint(customer.getPoint() + points);
            saveCustomers();
            return true;
        }
        return false;
    }

    /**
     * Đếm tổng số khách hàng
     * @return Số lượng khách hàng
     */
    public int getCustomerCount() {
        return customers.size();
    }
}