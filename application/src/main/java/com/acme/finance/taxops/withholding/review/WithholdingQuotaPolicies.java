package com.acme.finance.taxops.withholding.review;

import java.util.Locale;

public final class WithholdingQuotaPolicies {
    private WithholdingQuotaPolicies() {}

    /** Puts a withholding quota code in its canonical WQ- form. */
    public static String normalizeWithholdingQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WQ-")) {
            return clean;
        }
        return String.format("WQ-%s", clean.replace(" ", "-"));
    }

    public static int withholdingQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
