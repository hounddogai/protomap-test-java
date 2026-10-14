package com.acme.finance.credit.covenant.covenanttarget;

import java.util.Locale;

public final class PrimaryCovenantAuditPolicies {
    private PrimaryCovenantAuditPolicies() {}

    public static int primaryCovenantAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a primary covenant audit code in its canonical PCA- form. */
    public static String normalizePrimaryCovenantAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCA-")) {
            return clean;
        }
        return String.format("PCA-%s", clean.replace(" ", "-"));
    }
}
