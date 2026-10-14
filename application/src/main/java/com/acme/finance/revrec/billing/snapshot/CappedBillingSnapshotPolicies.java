package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CappedBillingSnapshotPolicies {
    private CappedBillingSnapshotPolicies() {}

    public static double cappedBillingSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.83;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a capped billing snapshot code in its canonical CBS- form. */
    public static String normalizeCappedBillingSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CBS-")) {
            return clean;
        }
        return String.format("CBS-%s", clean.replace(" ", "-"));
    }

    public static int cappedBillingSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
