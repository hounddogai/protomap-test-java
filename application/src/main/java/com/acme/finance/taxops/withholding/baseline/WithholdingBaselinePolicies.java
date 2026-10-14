package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WithholdingBaselinePolicies {
    private WithholdingBaselinePolicies() {}

    public static String withholdingBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a withholding baseline score falls in. */
    public static String classifyWithholdingBaseline(double score) {
        if (score < 74.7) {
            return "watch";
        }
        if (score < 81.2) {
            return "low";
        }
        return "elevated";
    }

    /** Puts a withholding baseline code in its canonical WB- form. */
    public static String normalizeWithholdingBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WB-")) {
            return clean;
        }
        return String.format("WB-%s", clean.replace(" ", "-"));
    }
}
