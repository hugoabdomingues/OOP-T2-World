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

    /**
     * Novo construtor que recebe uma string e decompõe em int's
     * @param tempoString String a ser split
     * @return tempo total em segundos
     */
    public T2time (String tempoString) {
        String[] partida = tempoString.split(":");

        try {
            int hora = Integer.parseInt(partida[0]);
            int minutos = Integer.parseInt(partida[1]);
            int segundos = Integer.parseInt(partida[2]);

            int totalSegundos = (hora * 3600) + (minutos * 60) + segundos;
                if (totalSegundos >= T2DAYSECONDS || totalSegundos < 0) {
                    throw new IllegalArgumentException("tempo inserido fora do intervalo do «relógio» do planeta");
                }
                this.seconds = totalSegundos;
        } catch (NumberFormatException castError) {
            throw new IllegalArgumentException ("tempo inserido inválido");
        }


    }

    /**
     * boolean para verificar se o tempo inserido é válido ou não
     * @param bString String com formato 00:00:00
     * @return true se for um tempo válido e false se não for um tempo válido.
     */
    public static boolean isTime(String bString) {

        if (bString == null) {
            return false;
        }
        String[] stringPartida = bString.split(":");
        if (stringPartida.length == 3) {
            return true;
        }
        return false;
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
    