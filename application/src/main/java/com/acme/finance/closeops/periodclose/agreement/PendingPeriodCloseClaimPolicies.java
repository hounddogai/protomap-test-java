package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingPeriodCloseClaimPolicies {
    private PendingPeriodCloseClaimPolicies() {}

    public static double pendingPeriodCloseClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int pendingPeriodCloseClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a pending period close claim code in its canonical PPCC- form. */
    public static String normalizePendingPeriodCloseClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PPCC-")) {
            return clean;
        }
        return String.format("PPCC-%s", clean.replace(" ", "-"));
    }

    public static String pendingPeriodCloseClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
