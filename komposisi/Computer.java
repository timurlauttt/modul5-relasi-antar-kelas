public class Computer {
    private CPU cpu;
    private Monitor monitor;

    public Computer(String cpuName, String monitorName){
        this.cpu = new CPU(cpuName);
        this.monitor = new Monitor(monitorName);
    }

    public void tampilkanSpesifikasi(){
        System.out.println("spesifikasi:");
        cpu.tampilkan();
        monitor.tampilkan();
    }
}
