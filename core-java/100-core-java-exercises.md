# 100 Core Java Exercises

Bo bai tap nay dung de luyen Core Java voi Java 8. Cac bai duoc sap xep tu co ban den nang cao. Moi bai nen co code rieng, README ngan neu can, va commit len GitHub sau khi hoan thanh mot nhom bai.

## Level 1: Java Basics

1. Viet chuong trinh in ra ten, tuoi, muc tieu hoc Java Backend cua ban.
2. Nhap vao 2 so nguyen va in ra tong, hieu, tich, thuong.
3. Nhap vao chieu dai va chieu rong, tinh chu vi va dien tich hinh chu nhat.
4. Nhap vao ban kinh, tinh chu vi va dien tich hinh tron.
5. Nhap vao nhiet do Celsius, chuyen sang Fahrenheit.
6. Nhap vao mot so nguyen, kiem tra so chan hay le.
7. Nhap vao mot nam, kiem tra nam nhuan.
8. Nhap vao 3 so, tim so lon nhat va so nho nhat.
9. Nhap vao diem trung binh, xep loai hoc luc theo thang diem 10.
10. Nhap vao mot ky tu, kiem tra la chu cai, chu so hay ky tu dac biet.

## Level 2: Conditions And Loops

11. In cac so tu 1 den n.
12. In cac so chan tu 1 den n.
13. Tinh tong cac so tu 1 den n.
14. Tinh tong cac so chan va tong cac so le tu 1 den n.
15. Tinh giai thua cua n.
16. Kiem tra mot so co phai so nguyen to hay khong.
17. In tat ca so nguyen to tu 1 den n.
18. Kiem tra mot so co phai so hoan hao hay khong.
19. Kiem tra mot so co phai so Armstrong hay khong.
20. In bang cuu chuong tu 1 den 10.

## Level 3: Methods

21. Viet method `isEven(int n)` kiem tra so chan.
22. Viet method `max(int a, int b, int c)` tra ve so lon nhat.
23. Viet method `factorial(int n)` tinh giai thua.
24. Viet method `isPrime(int n)` kiem tra so nguyen to.
25. Viet method `reverseNumber(int n)` dao nguoc so nguyen.
26. Viet method `sumDigits(int n)` tinh tong cac chu so.
27. Viet method `gcd(int a, int b)` tim uoc chung lon nhat.
28. Viet method `lcm(int a, int b)` tim boi chung nho nhat.
29. Viet method overload `area()` de tinh dien tich hinh vuong, hinh chu nhat, hinh tron.
30. Viet chuong trinh menu console cho phep chon cac chuc nang tinh toan co ban.

## Level 4: Arrays

31. Nhap mang n so nguyen va in ra mang.
32. Tinh tong cac phan tu trong mang.
33. Tim phan tu lon nhat va nho nhat trong mang.
34. Dem so phan tu chan va so phan tu le trong mang.
35. Tinh trung binh cong cac phan tu trong mang.
36. Tim vi tri cua mot gia tri x trong mang.
37. Xoa mot phan tu tai vi tri k trong mang.
38. Chen mot phan tu x vao vi tri k trong mang.
39. Sap xep mang tang dan khong dung thu vien co san.
40. Gop 2 mang so nguyen thanh mot mang moi.

## Level 5: Strings

41. Nhap mot chuoi va dem so ky tu.
42. Dem so chu cai, chu so va ky tu dac biet trong chuoi.
43. Dao nguoc mot chuoi.
44. Kiem tra chuoi co phai palindrome hay khong.
45. Dem so tu trong mot cau.
46. Viet hoa chu cai dau moi tu trong chuoi.
47. Dem tan suat xuat hien cua tung ky tu trong chuoi.
48. Xoa khoang trang thua trong chuoi.
49. Tim tu dai nhat trong cau.
50. Kiem tra 2 chuoi co phai anagram hay khong.

## Level 6: OOP Basics

51. Tao class `Student` gom id, name, age, gpa va method `displayInfo()`.
52. Tao constructor khong tham so va constructor co tham so cho `Student`.
53. Viet getter/setter cho `Student`, validate age > 0 va gpa tu 0 den 10.
54. Tao class `Rectangle` co width, height va method tinh dien tich, chu vi.
55. Tao class `BankAccount` co accountNumber, ownerName, balance, method deposit va withdraw.
56. Tao class `Book` co title, author, price, quantity va method tinh tong gia tri ton kho.
57. Tao class `Employee` co id, name, salary va method tang luong theo phan tram.
58. Tao class `Product` va viet chuong trinh quan ly danh sach san pham bang mang.
59. Tao class `ClassRoom` chua danh sach `Student`, tinh diem trung binh ca lop.
60. Viet chuong trinh console quan ly sinh vien: them, sua, xoa, tim kiem, hien thi.

## Level 7: OOP Advanced

61. Tao abstract class `Shape` va cac class `Circle`, `Rectangle`, `Triangle` ke thua, moi class tinh dien tich rieng.
62. Tao interface `Payable` va cac class `FullTimeEmployee`, `PartTimeEmployee` implement tinh luong.
63. Tao class cha `Person`, class con `Student` va `Teacher`, override method `introduce()`.
64. Tao interface `Repository<T>` voi cac method add, update, delete, findById, findAll.
65. Tao custom exception `InvalidStudentException` khi du lieu sinh vien khong hop le.
66. Tao enum `OrderStatus` gom NEW, PAID, SHIPPING, COMPLETED, CANCELLED.
67. Tao class `Order` va xu ly thay doi trang thai don hang bang enum.
68. Viet vi du ve composition: `Order` co danh sach `OrderItem`.
69. Viet vi du ve polymorphism: danh sach `Shape`, tinh tong dien tich tat ca shape.
70. Thiet ke ung dung console quan ly thu vien voi Book, Member, BorrowTicket.

## Level 8: Collections And Generics

71. Quan ly danh sach sinh vien bang `ArrayList<Student>`.
72. Tim sinh vien co GPA cao nhat trong `ArrayList<Student>`.
73. Sap xep sinh vien theo GPA giam dan bang `Comparator`.
74. Sap xep sinh vien theo ten tang dan, neu trung ten thi sap xep theo tuoi.
75. Dung `HashSet` de loai bo cac so trung lap trong danh sach.
76. Dung `HashMap<String, Integer>` de dem tan suat tu trong mot doan van.
77. Dung `Map<String, List<Student>>` de nhom sinh vien theo ten lop.
78. Tao generic class `Box<T>` luu mot gia tri bat ky.
79. Tao generic repository `InMemoryRepository<T, ID>` de luu du lieu bang `Map`.
80. Viet chuong trinh quan ly san pham bang `ArrayList`, co tim kiem, sap xep, loc theo gia.

## Level 9: Exception, File IO, Date Time

81. Viet chuong trinh nhap tuoi, neu tuoi < 0 thi nem custom exception.
82. Viet chuong trinh chia 2 so, xu ly loi chia cho 0 va loi nhap sai dinh dang.
83. Ghi danh sach sinh vien ra file text.
84. Doc danh sach sinh vien tu file text va hien thi ra man hinh.
85. Doc file CSV danh sach san pham va chuyen thanh `List<Product>`.
86. Ghi `List<Product>` ra file CSV.
87. Viet chuong trinh dem so dong, so tu, so ky tu trong mot file text.
88. Dung `LocalDate` de tinh tuoi tu ngay sinh.
89. Dung `LocalDateTime` va `DateTimeFormatter` de format thoi gian tao don hang.
90. Viet ung dung console ghi log hanh dong nguoi dung vao file `app.log`.

## Level 10: Java 8, Streams, Multithreading

91. Dung lambda de sap xep danh sach sinh vien theo GPA.
92. Dung Stream `filter` de lay danh sach sinh vien co GPA >= 8.
93. Dung Stream `map` de lay danh sach ten sinh vien viet hoa.
94. Dung Stream `groupingBy` de nhom sinh vien theo lop.
95. Dung Stream `max` de tim san pham co gia cao nhat.
96. Dung `Optional` de xu ly ket qua tim kiem sinh vien theo id.
97. Tao 2 thread: mot thread in so chan, mot thread in so le tu 1 den 100.
98. Viet vi du race condition khi nhieu thread cung tang bien counter.
99. Sua bai 98 bang `synchronized` hoac `AtomicInteger`.
100. Xay dung mini app Core Java quan ly sinh vien bang console, luu du lieu vao file CSV, co chuc nang them, sua, xoa, tim kiem, sap xep, thong ke va xu ly exception.

## Goi y cach lam

- Moi level tao mot thu muc rieng trong `core-java`, vi du `core-java/basics/exercise-01`.
- Moi bai nen co file `Main.java` de chay nhanh.
- Bai lon nen tach thanh cac class ro rang: model, service, repository, exception.
- Sau moi 5 den 10 bai, commit len GitHub mot lan.

## Goi y commit

```powershell
git add .
git commit -m "Add 100 Core Java exercises"
git push
```
