package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedCreditLinePlanPolicies {
    private BatchedCreditLinePlanPolicies() {}

    /** Names the band a batched credit line plan score falls in. */
    public static String classifyBatchedCreditLinePlan(double score) {
        if (score < 60.1) {
            return "minimal";
        }
        if (score < 60.7) {
            return "ok";
        }
        if (score < 83.5) {
            return "elevated";
        }
        return "medium";
    }

    public static List<String> mergeBatchedCreditLinePlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int batchedCreditLinePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
