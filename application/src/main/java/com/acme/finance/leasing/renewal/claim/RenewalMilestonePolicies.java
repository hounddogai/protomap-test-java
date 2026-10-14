package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RenewalMilestonePolicies {
    private RenewalMilestonePolicies() {}

    public static int renewalMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a renewal milestone code in its canonical RM- form. */
    public static String normalizeRenewalMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RM-")) {
            return clean;
        }
        return String.format("RM-%s", clean.replace(" ", "-"));
    }

    public static double renewalMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.52;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
