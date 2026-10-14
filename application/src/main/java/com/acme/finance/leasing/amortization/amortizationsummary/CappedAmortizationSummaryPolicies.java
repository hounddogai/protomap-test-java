package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.Locale;

public final class CappedAmortizationSummaryPolicies {
    private CappedAmortizationSummaryPolicies() {}

    /** Puts a capped amortization summary code in its canonical CAS- form. */
    public static String normalizeCappedAmortizationSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CAS-")) {
            return clean;
        }
        return String.format("CAS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a capped amortization summary score falls in. */
    public static String classifyCappedAmortizationSummary(double score) {
        if (score < 5.2) {
            return "minimal";
        }
        if (score < 14.3) {
            return "ok";
        }
        if (score < 46.7) {
            return "low";
        }
        return "critical";
    }
}
