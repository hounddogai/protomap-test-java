package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TaxLotSegmentPolicies {
    private TaxLotSegmentPolicies() {}

    /** Puts a tax lot segment code in its canonical TLS- form. */
    public static String normalizeTaxLotSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLS-")) {
            return clean;
        }
        return String.format("TLS-%s", clean.replace(" ", "-"));
    }

    public static String taxLotSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a tax lot segment score falls in. */
    public static String classifyTaxLotSegment(double score) {
        if (score < 20.7) {
            return "medium";
        }
        if (score < 22.4) {
            return "high";
        }
        return "critical";
    }
}
