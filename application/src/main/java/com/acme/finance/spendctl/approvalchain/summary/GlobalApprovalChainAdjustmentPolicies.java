package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalApprovalChainAdjustmentPolicies {
    private GlobalApprovalChainAdjustmentPolicies() {}

    public static double globalApprovalChainAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a global approval chain adjustment score falls in. */
    public static String classifyGlobalApprovalChainAdjustment(double score) {
        if (score < 41.8) {
            return "minimal";
        }
        if (score < 60.1) {
            return "medium";
        }
        return "elevated";
    }

    public static List<String> mergeGlobalApprovalChainAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
