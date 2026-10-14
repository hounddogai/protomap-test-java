package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientProvisionCyclePolicies {
    private LenientProvisionCyclePolicies() {}

    public static double lenientProvisionCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a lenient provision cycle code in its canonical LPC- form. */
    public static String normalizeLenientProvisionCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPC-")) {
            return clean;
        }
        return String.format("LPC-%s", clean.replace(" ", "-"));
    }

    public static int lenientProvisionCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
