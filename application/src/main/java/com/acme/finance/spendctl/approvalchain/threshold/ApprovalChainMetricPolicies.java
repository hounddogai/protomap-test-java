package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainMetricPolicies {
    private ApprovalChainMetricPolicies() {}

    public static double approvalChainMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a approval chain metric score falls in. */
    public static String classifyApprovalChainMetric(double score) {
        if (score < 53.5) {
            return "watch";
        }
        if (score < 59.6) {
            return "elevated";
        }
        if (score < 85.5) {
            return "medium";
        }
        return "critical";
    }

    public static int approvalChainMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeApprovalChainMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
