package Ex08;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int count = 0;
        while (true) {
            System.out.println("===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo Học lực");
            System.out.println("4. Sắp xếp theo học lực giảm dần");
            System.out.println("5. Thoát");
            System.out.println("==================================");
            System.out.print("Chọn chức năng: ");

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên muoons thêm: ");
                    int n = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < n; i++) {
                        if (count >= 100) {
                            System.err.println("Danh sách đầy");
                            break;
                        }
                        System.out.println("Nhập thông tin sinh viên:");
                        String idInput;
                        while (true) {
                            System.out.print("NNhập mã sinh viên:: ");
                            idInput = sc.nextLine();
                            if (idInput.matches("^SV\\d{3}$")) {
                                break;
                            } else {
                                System.err.println("Phải bawts đầu bằng'SV' và 3 chữ số.");
                            }
                        }
                        System.out.print("Nhập tên SV: ");
                        String nameInput = sc.nextLine();
                        System.out.print("Nhập điểm TB: ");
                        double scoreInput = Double.parseDouble(sc.nextLine());
                        students[count] = new Student(idInput, nameInput, scoreInput);
                        count++;
                    }
                    break;
                case 2:
                    if (count == 0) {
                        System.err.println("Danh sách trống!");
                    } else {
                        System.out.println("--- DANH SÁCH SINH VIÊN ---");
                        for (int i = 0; i < count; i++) {
                            System.out.println(students[i].toString());
                        }
                    }
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh.");
                    System.exit(0);
                    break;
                default:
                    System.err.println("Chọn không hợp lệ !");
            }
        }
    }
}
