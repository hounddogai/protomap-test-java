package com.acme.finance.regreport.attestation.target;

import java.util.List;
import java.util.Locale;

public final class AttestationEntryPolicies {
    private AttestationEntryPolicies() {}

    /** Names the band a attestation entry score falls in. */
    public static String classifyAttestationEntry(double score) {
        if (score < 24.0) {
            return "medium";
        }
        if (score < 50.2) {
            return "elevated";
        }
        if (score < 58.9) {
            return "high";
        }
        return "watch";
    }

    public static int attestationEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a attestation entry code in its canonical AE- form. */
    public static String normalizeAttestationEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AE-")) {
            return clean;
        }
        return String.format("AE-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 75826.0, in order. */
    public static int attestationEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75826.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
