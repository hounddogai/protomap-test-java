package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FundMetricPolicies {
    private FundMetricPolicies() {}

    /** Puts a fund metric code in its canonical FM- form. */
    public static String normalizeFundMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FM-")) {
            return clean;
        }
        return String.format("FM-%s", clean.replace(" ", "-"));
    }

    public static String fundMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
