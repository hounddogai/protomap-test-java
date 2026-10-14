package com.acme.finance.credit.creditline.checkpoint;

import java.util.Locale;

public final class CreditLineCheckpointPolicies {
    private CreditLineCheckpointPolicies() {}

    /** Names the band a credit line checkpoint score falls in. */
    public static String classifyCreditLineCheckpoint(double score) {
        if (score < 22.1) {
            return "critical";
        }
        if (score < 74.6) {
            return "medium";
        }
        return "ok";
    }

    /** Puts a credit line checkpoint code in its canonical CLC- form. */
    public static String normalizeCreditLineCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLC-")) {
            return clean;
        }
        return String.format("CLC-%s", clean.replace(" ", "-"));
    }
}
