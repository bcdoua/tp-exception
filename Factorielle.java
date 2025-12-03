class negativeException extends Exception {
    public negativeException(String message) {
        super(message);
    }
}
public class Factorielle {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java Factorielle <entier>");
            return;
        }

        try {
            int nbEntiers = Integer.parseInt(args[0]);

            if (nbEntiers < 0) {
                throw new negativeException(args[0] + " est négatif : la factorielle d'un nombre négatif n'est pas définie");
            }

            if (nbEntiers > 20) {
                throw new negativeException(args[0] + " est trop grand : la factorielle doit être ≤ 20 pour éviter le dépassement de capacité");
            }

            long factorielle = 1L;
            for (int i = 2; i <= nbEntiers; i++) {
                factorielle *= i;
            }

            System.out.println("La factorielle de " + nbEntiers + " est : " + factorielle);
        } catch (NumberFormatException e) {
            System.out.println("La base de la factorielle doit être ENTIERE");
        } catch (negativeException e) {
            System.out.println(e.getMessage());
        }
    }
}