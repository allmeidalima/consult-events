public enum EventCategory {
    FESTA,
    ESPORTIVO,
    SHOW,
    PALESTRA,
    OUTROS;

    public static EventCategory fromInt(int i) {
        switch (i) {
            case 1: return FESTA;
            case 2: return ESPORTIVO;
            case 3: return SHOW;
            case 4: return PALESTRA;
            default: return OUTROS;
        }
    }
}