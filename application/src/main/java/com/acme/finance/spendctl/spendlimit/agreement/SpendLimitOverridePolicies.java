package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SpendLimitOverridePolicies {
    private SpendLimitOverridePolicies() {}

    public static String spendLimitOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a spend limit override code in its canonical SLO- form. */
    public static String normalizeSpendLimitOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLO-")) {
            return clean;
        }
        return String.format("SLO-%s", clean.replace(" ", "-"));
    }

    /** Names the band a spend limit override score falls in. */
    public static String classifySpendLimitOverride(double score) {
        if (score < 49.1) {
            return "critical";
        }
        if (score < 76.8) {
            return "medium";
        }
        return "high";
    }

    public static int spendLimitOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
