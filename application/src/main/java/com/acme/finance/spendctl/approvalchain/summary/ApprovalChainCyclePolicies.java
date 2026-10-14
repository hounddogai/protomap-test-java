package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainCyclePolicies {
    private ApprovalChainCyclePolicies() {}

    /** Names the band a approval chain cycle score falls in. */
    public static String classifyApprovalChainCycle(double score) {
        if (score < 5.4) {
            return "high";
        }
        if (score < 45.1) {
            return "watch";
        }
        if (score < 95.3) {
            return "medium";
        }
        return "minimal";
    }

    public static List<String> mergeApprovalChainCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
