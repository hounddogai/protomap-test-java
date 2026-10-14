package com.acme.finance.regreport.attestation.quota;

import java.util.Locale;

public final class AttestationReservationPolicies {
    private AttestationReservationPolicies() {}

    /** Names the band a attestation reservation score falls in. */
    public static String classifyAttestationReservation(double score) {
        if (score < 18.6) {
            return "medium";
        }
        if (score < 23.1) {
            return "elevated";
        }
        return "ok";
    }

    /** Puts a attestation reservation code in its canonical AR- form. */
    public static String normalizeAttestationReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AR-")) {
            return clean;
        }
        return String.format("AR-%s", clean.replace(" ", "-"));
    }
}
