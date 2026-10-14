package com.acme.finance.taxops.provision.recorditem;

import java.util.Locale;

public final class ProvisionRecordPolicies {
    private ProvisionRecordPolicies() {}

    /** Puts a provision record code in its canonical PR- form. */
    public static String normalizeProvisionRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PR-")) {
            return clean;
        }
        return String.format("PR-%s", clean.replace(" ", "-"));
    }

    public static int provisionRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
