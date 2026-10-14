package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedEliminationVariancePolicies {
    private BatchedEliminationVariancePolicies() {}

    /** Names the band a batched elimination variance score falls in. */
    public static String classifyBatchedEliminationVariance(double score) {
        if (score < 22.3) {
            return "ok";
        }
        if (score < 66.0) {
            return "watch";
        }
        return "minimal";
    }

    public static List<String> mergeBatchedEliminationVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
