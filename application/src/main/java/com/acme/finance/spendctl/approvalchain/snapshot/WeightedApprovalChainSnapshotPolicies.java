package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedApprovalChainSnapshotPolicies {
    private WeightedApprovalChainSnapshotPolicies() {}

    /** Names the band a weighted approval chain snapshot score falls in. */
    public static String classifyWeightedApprovalChainSnapshot(double score) {
        if (score < 39.5) {
            return "medium";
        }
        if (score < 75.5) {
            return "minimal";
        }
        if (score < 82.3) {
            return "low";
        }
        return "critical";
    }

    /** Puts a weighted approval chain snapshot code in its canonical WACS- form. */
    public static String normalizeWeightedApprovalChainSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WACS-")) {
            return clean;
        }
        return String.format("WACS-%s", clean.replace(" ", "-"));
    }

    public static int weightedApprovalChainSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static double weightedApprovalChainSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.56;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
