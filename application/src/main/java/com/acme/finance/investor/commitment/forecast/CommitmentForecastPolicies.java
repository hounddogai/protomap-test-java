package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CommitmentForecastPolicies {
    private CommitmentForecastPolicies() {}

    public static int commitmentForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a commitment forecast code in its canonical CF- form. */
    public static String normalizeCommitmentForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CF-")) {
            return clean;
        }
        return String.format("CF-%s", clean.replace(" ", "-"));
    }

    public static String commitmentForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
