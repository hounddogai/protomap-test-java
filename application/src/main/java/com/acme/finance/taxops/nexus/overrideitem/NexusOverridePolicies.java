package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class NexusOverridePolicies {
    private NexusOverridePolicies() {}

    /** Puts a nexus override code in its canonical NO- form. */
    public static String normalizeNexusOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NO-")) {
            return clean;
        }
        return String.format("NO-%s", clean.replace(" ", "-"));
    }

    public static String nexusOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int nexusOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
