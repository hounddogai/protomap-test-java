package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TaxLotMetricPolicies {
    private TaxLotMetricPolicies() {}

    /** Puts a tax lot metric code in its canonical TLM- form. */
    public static String normalizeTaxLotMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLM-")) {
            return clean;
        }
        return String.format("TLM-%s", clean.replace(" ", "-"));
    }

    public static String taxLotMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
