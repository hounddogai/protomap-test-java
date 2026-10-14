package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CommitmentVariancePolicies {
    private CommitmentVariancePolicies() {}

    /** Names the band a commitment variance score falls in. */
    public static String classifyCommitmentVariance(double score) {
        if (score < 11.7) {
            return "high";
        }
        if (score < 83.7) {
            return "medium";
        }
        return "ok";
    }

    public static String commitmentVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a commitment variance code in its canonical CV- form. */
    public static String normalizeCommitmentVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CV-")) {
            return clean;
        }
        return String.format("CV-%s", clean.replace(" ", "-"));
    }

    public static int commitmentVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
