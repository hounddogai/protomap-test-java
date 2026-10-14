package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.Locale;

public final class PrimaryPaymentScheduleCheckpointPolicies {
    private PrimaryPaymentScheduleCheckpointPolicies() {}

    public static int primaryPaymentScheduleCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Puts a primary payment schedule checkpoint code in its canonical PPSC- form. */
    public static String normalizePrimaryPaymentScheduleCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PPSC-")) {
            return clean;
        }
        return String.format("PPSC-%s", clean.replace(" ", "-"));
    }
}
