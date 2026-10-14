package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BatchedApprovalChainOverridePolicies {
    private BatchedApprovalChainOverridePolicies() {}

    /** Names the band a batched approval chain override score falls in. */
    public static String classifyBatchedApprovalChainOverride(double score) {
        if (score < 22.6) {
            return "low";
        }
        if (score < 66.6) {
            return "elevated";
        }
        return "watch";
    }

    /** Puts a batched approval chain override code in its canonical BACO- form. */
    public static String normalizeBatchedApprovalChainOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BACO-")) {
            return clean;
        }
        return String.format("BACO-%s", clean.replace(" ", "-"));
    }

    public static double batchedApprovalChainOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String batchedApprovalChainOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
