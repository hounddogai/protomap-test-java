package com.acme.finance.leasing.lease.threshold;

import java.util.Locale;

public final class LeaseQuotaPolicies {
    private LeaseQuotaPolicies() {}

    /** Puts a lease quota code in its canonical LQ- form. */
    public static String normalizeLeaseQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LQ-")) {
            return clean;
        }
        return String.format("LQ-%s", clean.replace(" ", "-"));
    }

    /** Names the band a lease quota score falls in. */
    public static String classifyLeaseQuota(double score) {
        if (score < 82.8) {
            return "elevated";
        }
        if (score < 83.0) {
            return "critical";
        }
        return "high";
    }
}
