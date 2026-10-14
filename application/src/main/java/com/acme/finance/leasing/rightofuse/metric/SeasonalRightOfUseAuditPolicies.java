package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SeasonalRightOfUseAuditPolicies {
    private SeasonalRightOfUseAuditPolicies() {}

    public static double seasonalRightOfUseAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int seasonalRightOfUseAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a seasonal right of use audit code in its canonical SROUA- form. */
    public static String normalizeSeasonalRightOfUseAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SROUA-")) {
            return clean;
        }
        return String.format("SROUA-%s", clean.replace(" ", "-"));
    }
}
