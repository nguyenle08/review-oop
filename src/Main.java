import java.util.*;

abstract class SanPham {
    private String id;
    private String ten;
    private String moTa;
    private String danhMuc;
    private double gia;
    private int soLuong;
    private double giamGia = 0;

    public SanPham(String id, String ten, String moTa, String danhMuc, double gia, int soLuong) {
        this.id = id;
        this.ten = ten;
        this.moTa = moTa;
        this.danhMuc = danhMuc;
        this.gia = gia;
        this.soLuong = soLuong;
    }

    public String getId() { return id; }
    public String getTen() { return ten; }
    public String getMoTa() { return moTa; }
    public String getDanhMuc() { return danhMuc; }
    public double getGia() { return gia; }
    public int getSoLuong() { return soLuong; }
    public double getGiamGia() { return giamGia; }

    public void setMoTa(String moTa) { this.moTa = moTa; }
    public void setGia(double gia) { this.gia = gia; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
    public void setGiamGia(double giamGia) { this.giamGia = giamGia; }

    public abstract double tinhGiaBan();

    public double giaSauGiam() {
        return tinhGiaBan() * (100 - giamGia) / 100;
    }

    @Override
    public String toString() {
        return id + " | " + ten + " | " + danhMuc + " | Giá: " + gia +
                " | Giảm: " + giamGia + "%" + " | Bán: " + giaSauGiam() +
                " | SL: " + soLuong + " | " + moTa;
    }
}

class DoUong extends SanPham {
    public DoUong(String id, String ten, String moTa, double gia, int soLuong) {
        super(id, ten, moTa, "Đồ uống", gia, soLuong);
    }

    @Override
    public double tinhGiaBan() {
        return getGia() * 1.1;
    }
}

class DoAn extends SanPham {
    public DoAn(String id, String ten, String moTa, double gia, int soLuong) {
        super(id, ten, moTa, "Đồ ăn", gia, soLuong);
    }

    @Override
    public double tinhGiaBan() {
        return getGia();
    }
}

class CuaHang {
    private List<SanPham> danhSach = new ArrayList<>();

    public void themSP(SanPham sp) {
        danhSach.add(sp);
    }

    public void capNhatGia(String id, double giaMoi) {
        for (SanPham sp : danhSach) {
            if (sp.getId().equals(id)) {
                sp.setGia(giaMoi);
                System.out.println("Đã cập nhật giá cho " + sp.getTen());
            }
        }
    }

    public void hienThiTheoGia() {
        danhSach.stream()
                .sorted(Comparator.comparingDouble(SanPham::giaSauGiam))
                .forEach(System.out::println);
    }

    public void hienThiTheoDanhMuc(String dm) {
        for (SanPham sp : danhSach) {
            if (sp.getDanhMuc().equalsIgnoreCase(dm)) {
                System.out.println(sp);
            }
        }
    }

    public void tongGiaTriTonKho() {
        Map<String, Double> map = new HashMap<>();
        for (SanPham sp : danhSach) {
            double giaTri = sp.giaSauGiam() * sp.getSoLuong();
            map.put(sp.getDanhMuc(), map.getOrDefault(sp.getDanhMuc(), 0.0) + giaTri);
        }
        for (String dm : map.keySet()) {
            System.out.println(dm + " : " + map.get(dm));
        }
    }

    public void giamGiaSP(String id, double giam) {
        for (SanPham sp : danhSach) {
            if (sp.getId().equals(id)) {
                sp.setGiamGia(giam);
                System.out.println("Đã giảm giá " + giam + "% cho " + sp.getTen());
            }
        }
    }

    public void datHang(String id, int soLuong) {
        for (SanPham sp : danhSach) {
            if (sp.getId().equals(id)) {
                if (soLuong > sp.getSoLuong()) {
                    System.out.println("Không đủ hàng!");
                    return;
                }
                double tongTien = sp.giaSauGiam() * soLuong;
                sp.setSoLuong(sp.getSoLuong() - soLuong);
                System.out.println("Đặt hàng thành công. Tổng tiền = " + tongTien);
            }
        }
    }

    public void hienThiTatCa() {
        for (SanPham sp : danhSach) {
            System.out.println(sp);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        CuaHang ch = new CuaHang();

        ch.themSP(new DoUong("D1", "Cà phê sữa", "Ly cà phê sữa đá", 28000, 10));
        ch.themSP(new DoAn("A1", "Bánh mì thịt", "Ổ bánh mì thịt đặc biệt", 25000, 20));

        ch.capNhatGia("D1", 30000);

        System.out.println("\n-- Theo giá --");
        ch.hienThiTheoGia();

        System.out.println("\n-- Theo danh mục: Đồ ăn --");
        ch.hienThiTheoDanhMuc("Đồ ăn");

        System.out.println("\n-- Tổng giá trị tồn kho --");
        ch.tongGiaTriTonKho();

        ch.giamGiaSP("A1", 20);

        ch.datHang("A1", 5);

        System.out.println("\n-- Danh sách sau đặt hàng --");
        ch.hienThiTatCa();
    }
}
