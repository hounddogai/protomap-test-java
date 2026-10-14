package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DefaultStatutoryReturnSlotPolicies {
    private DefaultStatutoryReturnSlotPolicies() {}

    public static double defaultStatutoryReturnSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int defaultStatutoryReturnSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a default statutory return slot code in its canonical DSRS- form. */
    public static String normalizeDefaultStatutoryReturnSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DSRS-")) {
            return clean;
        }
        return String.format("DSRS-%s", clean.replace(" ", "-"));
    }
}
