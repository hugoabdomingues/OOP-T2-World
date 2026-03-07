/**
 * Classe que representa um relógio para o planeta T2 (exemplo)
 * @author Hugo_Domingues
 * @version 28-02-2026
 * @inv O tempo deve estar entre 00:00:00 e 13:27:15. A classe não consegue armazenar tempo além deste intervalo.
 */
public class T2time {

    static final int T2DAYSECONDS = 13 * 3600 + 27 * 60 + 16; //48436 secs/day
    private int seconds = 0; //valid range [0, T2DAYSECONDS-1]


    /**
     * @param secs an integer representing the number of seconds since midnight
     * @inv this.seconds in 0..T2DAYSECONDS-1
     * @post this.seconds==secs
     * @throws IllegalArgumentException if secs not in 0..T2DAYSECONDS-1
     */
    public T2time(int secs) {
        if (secs < 0 || secs >= T2DAYSECONDS)
            throw new IllegalArgumentException("0 <= secs < T2DAYSECONDS");
        this.seconds = secs;
    }

    /**
     * @param h an integer representing the number of hours since midnight
     * @param m an integer representing the number of min since h
     * @param s an integer representing the number of hours since m
     * @inv this.seconds in 0..T2DAYSECONDS-1
     * @post this.seconds = h*3600 + m*60 + s
     * @throws IllegalArgumentException if (h*3600 + m*60 + s) not in
    [0, T2DAYSECONDS-1]
     */
    public T2time(int h, int m, int s) {
        this(h*3600 + m*60 + s);
    }

    public static boolean isTime(String bString) {
        if (bString.contains(":")) {
            String[] partida = bString.split(":");
            try {
                int horas = Integer.parseInt(partida[0]);
                int minutos = Integer.parseInt(partida[1]);
                int segundos = Integer.parseInt(partida[2]);
            }catch (NumberFormatException erro) {
                throw new IllegalArgumentException("número inválido");
            }
            return true;

        }else {
            try {
                int cast = Integer.parseInt()
            }
        }


    }

    public static int converterSegundos(String aString){
        String[] partida = aString.split(":");
        try {
            int horas = Integer.parseInt(partida[0]);
            int minutos = Integer.parseInt(partida[1]);
            int segundos = Integer.parseInt(partida[2]);
            return (horas * 3600) + (minutos* 60) + segundos;
        }catch (NumberFormatException e) {
            throw new IllegalArgumentException("número inválido");
        }
    }
    /**
     * @return this.seconds
     */
    public int asSeconds() { return seconds; }


    /**
     * @return this.seconds formatted as "HH:MM:SS"
     */
    @Override
    public String toString() {
        int h = seconds / 3600;
        int m = (seconds % 3600) / 60;
        int s = (seconds % 3600) % 60;
        return String.format("%02d:%02d:%02d",h,m,s);
    }

    /**
     * @pre arg != null
     * @return new T2time with the sum of this and arg mod T2DAYSECONDS
     * @post this == old this
     */
    public T2time add(T2time arg) {
        int sum = (this.seconds + arg.asSeconds()) % T2DAYSECONDS;
        return new T2time(sum);
    }

}
    