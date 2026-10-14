package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualApprovalChainClaimPolicies {
    private ManualApprovalChainClaimPolicies() {}

    public static String manualApprovalChainClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double manualApprovalChainClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a manual approval chain claim score falls in. */
    public static String classifyManualApprovalChainClaim(double score) {
        if (score < 29.7) {
            return "low";
        }
        if (score < 49.2) {
            return "minimal";
        }
        return "elevated";
    }

    public static List<String> mergeManualApprovalChainClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
