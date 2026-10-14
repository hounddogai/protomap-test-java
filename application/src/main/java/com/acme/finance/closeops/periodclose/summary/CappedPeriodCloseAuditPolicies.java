package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CappedPeriodCloseAuditPolicies {
    private CappedPeriodCloseAuditPolicies() {}

    public static double cappedPeriodCloseAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.06;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a capped period close audit code in its canonical CPCA- form. */
    public static String normalizeCappedPeriodCloseAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPCA-")) {
            return clean;
        }
        return String.format("CPCA-%s", clean.replace(" ", "-"));
    }

    public static int cappedPeriodCloseAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
