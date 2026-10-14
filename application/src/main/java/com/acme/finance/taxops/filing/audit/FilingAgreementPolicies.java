package com.acme.finance.taxops.filing.audit;

import java.util.Locale;

public final class FilingAgreementPolicies {
    private FilingAgreementPolicies() {}

    public static int filingAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a filing agreement score falls in. */
    public static String classifyFilingAgreement(double score) {
        if (score < 2.0) {
            return "high";
        }
        if (score < 44.3) {
            return "critical";
        }
        if (score < 80.0) {
            return "elevated";
        }
        return "ok";
    }

    /** Puts a filing agreement code in its canonical FA- form. */
    public static String normalizeFilingAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FA-")) {
            return clean;
        }
        return String.format("FA-%s", clean.replace(" ", "-"));
    }
}
