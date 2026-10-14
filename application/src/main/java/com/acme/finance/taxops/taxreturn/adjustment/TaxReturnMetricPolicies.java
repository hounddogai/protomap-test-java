package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TaxReturnMetricPolicies {
    private TaxReturnMetricPolicies() {}

    /** Puts a tax return metric code in its canonical TRM- form. */
    public static String normalizeTaxReturnMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRM-")) {
            return clean;
        }
        return String.format("TRM-%s", clean.replace(" ", "-"));
    }

    public static int taxReturnMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String taxReturnMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
