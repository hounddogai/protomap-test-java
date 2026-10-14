package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PerformanceObligationMappingPolicies {
    private PerformanceObligationMappingPolicies() {}

    public static int performanceObligationMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a performance obligation mapping code in its canonical POM- form. */
    public static String normalizePerformanceObligationMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POM-")) {
            return clean;
        }
        return String.format("POM-%s", clean.replace(" ", "-"));
    }

    public static String performanceObligationMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
