
package guesthouse;

public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      ReserverPayer var1 = new ReserverPayer("Ali");
      Room var2 = new Room(101);
      Reservation var3 = new Reservation(1, var1, var2);
      var1.addReservation(var3);
      var2.allocateRoom(var3);
      GuestHouse var4 = new GuestHouse();
      var4.addReservation(var3);
      System.out.println(var4.cancelReservation(1));
      System.out.println(var4.cancelReservation(1));
   }
}
