package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CommitmentGroupPolicies {
    private CommitmentGroupPolicies() {}

    /** Puts a commitment group code in its canonical CG- form. */
    public static String normalizeCommitmentGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CG-")) {
            return clean;
        }
        return String.format("CG-%s", clean.replace(" ", "-"));
    }

    public static String commitmentGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double commitmentGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int commitmentGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
