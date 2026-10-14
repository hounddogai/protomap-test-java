package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LeaseBaselinePolicies {
    private LeaseBaselinePolicies() {}

    public static double leaseBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int leaseBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a lease baseline code in its canonical LB- form. */
    public static String normalizeLeaseBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LB-")) {
            return clean;
        }
        return String.format("LB-%s", clean.replace(" ", "-"));
    }
}
