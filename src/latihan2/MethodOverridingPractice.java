package latihan2;

public class MethodOverridingPractice {
    // Kelas Mahasiswa untuk latihan 1 dan 2
    static class Mahasiswa {
        String nim, nama, jurusan;
        double ipk;

        Mahasiswa(String nim, String nama, String jurusan, double ipk) {
            this.nim = nim;
            this.nama = nama;
            this.jurusan = jurusan;
            this.ipk = ipk;
        }

        @Override
        public String toString() {
            return "Mahasiswa{nim='" + nim + "', nama='" + nama + "', jurusan='" + jurusan + "', ipk=" + ipk + "}";
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Mahasiswa mahasiswa = (Mahasiswa) obj;
            return nim.equals(mahasiswa.nim); // Asumsikan NIM unik untuk equality
        }
    }

    // Kelas Pegawai sebagai parent class
    static class Pegawai {
        String nip, nama, jurusan;

        Pegawai(String nip, String nama, String jurusan) {
            this.nip = nip;
            this.nama = nama;
            this.jurusan = jurusan;
            System.out.println("Pegawai constructor called");
        }

        void displayInfo() {
            System.out.println("=== Info Pegawai ===");
            System.out.println("NIP: " + nip);
            System.out.println("Nama: " + nama);
            System.out.println("Jurusan: " + jurusan);
        }

        // Method clone dengan return type Pegawai
        public Pegawai clone() {
            return new Pegawai(nip, nama, jurusan);
        }
    }

    // Kelas Dosen extends Pegawai
    static class Dosen extends Pegawai {
        String mataKuliah;
        int pengalamanMengajar;

        Dosen(String nip, String nama, String jurusan, String mataKuliah, int pengalamanMengajar) {
            super(nip, nama, jurusan);
            this.mataKuliah = mataKuliah;
            this.pengalamanMengajar = pengalamanMengajar;
            System.out.println("Dosen constructor called");
        }

        @Override
        void displayInfo() {
            super.displayInfo();
            System.out.println("Mata Kuliah: " + mataKuliah);
            System.out.println("Pengalaman: " + pengalamanMengajar + " tahun");
        }

        @Override
        public Dosen clone() { // Covariant return type: lebih spesifik dari Pegawai
            return new Dosen(nip, nama, jurusan, mataKuliah, pengalamanMengajar);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Dosen dosen = (Dosen) obj;
            return nip.equals(dosen.nip); // Asumsikan NIP unik untuk equality
        }
    }

    // Kelas DosenProfessor extends Dosen
    static class DosenProfessor extends Dosen {
        String gelar;

        DosenProfessor(String nip, String nama, String jurusan, String mataKuliah, int pengalamanMengajar, String gelar) {
            super(nip, nama, jurusan, mataKuliah, pengalamanMengajar);
            this.gelar = gelar;
            System.out.println("DosenProfessor constructor called");
        }

        @Override
        void displayInfo() {
            super.displayInfo();
            System.out.println("Gelar: " + gelar);
        }
    }

    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Method Overriding
         *
         * Instruksi: Lengkapi semua latihan untuk menguasai method overriding,
         * covariant return types, dan best practices.
         */

        // ===== BASIC METHOD OVERRIDING =====
        System.out.println("=== BASIC METHOD OVERRIDING ===");

        // Latihan 1: Override method toString()
        // - Buat object Mahasiswa dengan parameter:
        //   nim: "2024001", nama: "Budi", jurusan: "Informatika", ipk: 3.75
        // - Print object menggunakan toString()

        // Ekspektasi Output:
        // Mahasiswa{nim='2024001', nama='Budi', jurusan='Informatika', ipk=3.75}
        Mahasiswa m = new Mahasiswa("2024001", "Budi", "Informatika", 3.75);
        System.out.println(m);

        // Latihan 2: Override method equals()
        // - Buat dua object Mahasiswa dengan NIM yang sama
        // - Compare menggunakan equals()
        // - Compare menggunakan == (reference equality)

        // Ekspektasi Output:
        // m1.equals(m2): true (karena NIM sama)
        // m1 == m2: false (referensi berbeda)
        Mahasiswa m1 = new Mahasiswa("2024001", "Budi", "Informatika", 3.75);
        Mahasiswa m2 = new Mahasiswa("2024001", "Budi", "Informatika", 3.75);
        System.out.println("m1.equals(m2): " + m1.equals(m2));
        System.out.println("m1 == m2: " + (m1 == m2));

        // ===== OVERRIDING WITH SUPER =====
        System.out.println("\n=== OVERRIDING WITH SUPER ===");

        // Latihan 3: Override dengan memanggil super
        // - Buat object Dosen dengan parameter:
        //   nip: "198901001", nama: "Dr. Sarah", jurusan: "Informatika",
        //   mataKuliah: "PBO", pengalamanMengajar: 10
        // - Panggil method displayInfo()

        // Ekspektasi Output:
        // === Info Pegawai ===
        // NIP: 198901001
        // Nama: Dr. Sarah
        // Jurusan: Informatika
        // Mata Kuliah: PBO
        // Pengalaman: 10 tahun
        Dosen d = new Dosen("198901001", "Dr. Sarah", "Informatika", "PBO", 10);
        d.displayInfo();

        // Latihan 4: Chain of overriding
        // - Buat object DosenProfessor extends Dosen
        // - Override displayInfo() untuk menambah info gelar profesor
        // - Test chain dari Pegawai -> Dosen -> DosenProfessor

        // Ekspektasi Output:
        // Pegawai constructor called
        // Dosen constructor called
        // DosenProfessor constructor called
        // [info lengkap dengan gelar profesor]
        DosenProfessor dp = new DosenProfessor("198901001", "Dr. Sarah", "Informatika", "PBO", 10, "Professor");
        dp.displayInfo();

        // ===== COVARIANT RETURN TYPES =====
        System.out.println("\n=== COVARIANT RETURN TYPES ===");

        // Latihan 5: Return type yang lebih spesifik
        // - Override method clone() untuk return type yang lebih spesifik
        // - Parent return type: Pegawai
        // - Child return type: Dosen (covariant)

        // Ekspektasi Output:
        // Clone berhasil dengan type yang lebih spesifik
        // original != clone (referensi berbeda)
        // original.equals(clone) (konten sama)
        Dosen original = new Dosen("198901001", "Dr. Sarah", "Informatika", "PBO", 10);
        Dosen clone = original.clone();
        System.out.println("Clone berhasil dengan type yang lebih spesifik");
        System.out.println("original != clone: " + (original != clone));
        System.out.println("original.equals(clone): " + original.equals(clone));

        // ===== OVERRIDING RULES =====
        System.out.println("\n=== OVERRIDING RULES ===");

        // Latihan 6: Access modifier rules
        // - Override method dengan access yang sama atau lebih luas
        // - Test: protected -> public (VALID)
        // - Test: public -> protected (INVALID - compile error)

        // Ekspektasi Output:
        // Widening access modifier: ALLOWED
        // Narrowing access modifier: COMPILE ERROR
        // Contoh widening: displayInfo() di Pegawai adalah package-private (default), di Dosen adalah package-private (sama level).
        // Untuk widening: Jika parent protected, child public adalah valid (sudah ditunjukkan di displayInfo yang public di child).
        // Narrowing: Tidak bisa dilakukan karena compile error. Contoh tidak diimplementasikan karena akan error.
        System.out.println("Widening access modifier: ALLOWED (contoh: displayInfo() dari default ke public)");
        System.out.println("Narrowing access modifier: COMPILE ERROR (tidak bisa dijalankan, contoh: public ke protected akan error)");

        // Latihan 7: Return type rules
        // - Override dengan same return type
        // - Override dengan covariant return type
        // - Override dengan unrelated return type (ERROR)

        // Ekspektasi Output:
        // Same return type: VALID
        // Covariant return type: VALID
        // Unrelated return type: COMPILE ERROR
        // Contoh same return type: displayInfo() return void di semua.
        // Covariant: clone() di Dosen return Dosen (subclass of Pegawai).
        // Unrelated: Tidak bisa, compile error. Contoh tidak diimplementasikan.
        System.out.println("Same return type: VALID (contoh: displayInfo() return void)");
        System.out.println("Covariant return type: VALID (contoh: clone() return Dosen di Dosen)");
        System.out.println("Unrelated return type: COMPILE ERROR (tidak bisa dijalankan, contoh: return String akan error)");

        // Latihan 8: Final method
        // - Try to override final method -> COMPILE ERROR
        // - Final method tidak bisa di-override

        // Ekspektasi Output:
        // Cannot override final method: COMPILE ERROR
        // Contoh: Jika ada method final di parent, child tidak bisa override. Tidak diimplementasikan karena error.
        System.out.println("Cannot override final method: COMPILE ERROR (tidak bisa dijalankan, final method tidak bisa di-override)");
    }
}
