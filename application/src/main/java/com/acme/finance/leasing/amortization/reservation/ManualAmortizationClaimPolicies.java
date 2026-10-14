package com.acme.finance.leasing.amortization.reservation;

import java.util.Locale;

public final class ManualAmortizationClaimPolicies {
    private ManualAmortizationClaimPolicies() {}

    public static int manualAmortizationClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a manual amortization claim code in its canonical MAC- form. */
    public static String normalizeManualAmortizationClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MAC-")) {
            return clean;
        }
        return String.format("MAC-%s", clean.replace(" ", "-"));
    }
}
