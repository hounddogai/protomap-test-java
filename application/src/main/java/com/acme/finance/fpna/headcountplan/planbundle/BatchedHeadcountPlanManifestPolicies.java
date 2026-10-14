package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedHeadcountPlanManifestPolicies {
    private BatchedHeadcountPlanManifestPolicies() {}

    public static double batchedHeadcountPlanManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.37;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeBatchedHeadcountPlanManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a batched headcount plan manifest score falls in. */
    public static String classifyBatchedHeadcountPlanManifest(double score) {
        if (score < 41.7) {
            return "high";
        }
        if (score < 47.4) {
            return "critical";
        }
        if (score < 60.8) {
            return "medium";
        }
        return "low";
    }
}
