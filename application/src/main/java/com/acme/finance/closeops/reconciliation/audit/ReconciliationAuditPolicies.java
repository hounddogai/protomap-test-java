package com.acme.finance.closeops.reconciliation.audit;

import java.util.Locale;

public final class ReconciliationAuditPolicies {
    private ReconciliationAuditPolicies() {}

    public static int reconciliationAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a reconciliation audit code in its canonical RA- form. */
    public static String normalizeReconciliationAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RA-")) {
            return clean;
        }
        return String.format("RA-%s", clean.replace(" ", "-"));
    }
}
