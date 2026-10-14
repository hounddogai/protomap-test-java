package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RenewalCheckpointPolicies {
    private RenewalCheckpointPolicies() {}

    public static double renewalCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int renewalCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a renewal checkpoint code in its canonical RC- form. */
    public static String normalizeRenewalCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RC-")) {
            return clean;
        }
        return String.format("RC-%s", clean.replace(" ", "-"));
    }
}
