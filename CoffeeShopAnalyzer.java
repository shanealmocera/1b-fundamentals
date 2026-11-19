public class CoffeeShopAnalyzer { // ito yung class
    public static void main(String[] args) { // dito nagsisimula magrun yung program

        int[] weeklySales = {120, 145, 130, 155, 180, 210, 195}; // array ng bilang ng cups na nabenta bawat araw (Mon-Sun)
        String[] daysOfWeek = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"}; // pangalan ng araw

        System.out.println("--- Daily Sales ---"); // nagpprint ng title ng daily sales
        for (int i = 0; i < weeklySales.length; i++) { // loop gang index 0 hanggang huling index ng array
            System.out.println(daysOfWeek[i] + " sales: " + weeklySales[i]); // nagpprint ng araw at benta
        }
        int totalSales = 0; // variable na pag-iipunan ng total na nagsisimula sa 0

        for (int dailySale : weeklySales) { // bawat elements ng array kinukuha isa-isa bilang dailySale
            totalSales += dailySale; // dinadagdag yung benta ng araw sa totalSales
        }

        // yung casting ng totalSales to double para hindi maputol yung decimal (integer division truncation)
        double averageSales = (double) totalSales / weeklySales.length; // total na hinati sa dami ng araw = average
        System.out.println("\n--- Weekly Summary ---"); // dito nagpprint yung ng title ng summary
        System.out.println("Total Sales: " + totalSales + " cups"); // print ng total ng benta sa isang linggo
        System.out.println("Average Daily Sales: " + averageSales + " cups"); // tapos dito namn yung print ng average na benta bawat araw

        int maxSales = weeklySales[0]; // nagstart yung maximum sa unang elements ng array
        int minSales = weeklySales[0]; // sinimulan yung minimum sa unang elements din
        String bestDay = daysOfWeek[0]; // dito kung anong araw ang pinakamabenta
        String worstDay = daysOfWeek[0]; // tapos kung anong araw ang pinakamahina ang benta ito

        for (int i = 1; i < weeklySales.length; i++) { // nagsisimula sa index 1 dahil yung index 0 ay nakatakda na sa max/min
            if (weeklySales[i] > maxSales) { // kung mas malaki yung kasalukuyang benta kesa sa maxSales
                maxSales = weeklySales[i]; // iupdate yung maxSales sa bagong pinakamataas
                bestDay = daysOfWeek[i]; // iupdate din yung best day
            }

            // nagchcheck para sa new minimum
            if (weeklySales[i] < minSales) { // kung mas maliit yung kasalukuyang benta kesa sa minSales
                minSales = weeklySales[i]; //iupdate yung minSales sa bagong pinakamababa
                worstDay = daysOfWeek[i]; // iupdate din yung worst day
            }
        } // dio nagtatapos yung loop

        System.out.println("\n--- Bests and Worsts ---"); // print ng title ng best at worst
        System.out.println("Best day was " + bestDay + " with " + maxSales + " cups."); // print ng pinakamabentang araw
        System.out.println("Slowest day was " + worstDay + " with " + minSales + " cups."); // print ng pinakamahinang araw
    }
}
