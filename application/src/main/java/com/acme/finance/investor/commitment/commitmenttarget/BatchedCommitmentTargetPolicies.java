package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BatchedCommitmentTargetPolicies {
    private BatchedCommitmentTargetPolicies() {}

    public static double batchedCommitmentTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String batchedCommitmentTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a batched commitment target code in its canonical BCT- form. */
    public static String normalizeBatchedCommitmentTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BCT-")) {
            return clean;
        }
        return String.format("BCT-%s", clean.replace(" ", "-"));
    }
}
