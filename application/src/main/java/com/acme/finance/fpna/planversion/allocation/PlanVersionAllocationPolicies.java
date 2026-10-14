package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAllocationPolicies {
    private PlanVersionAllocationPolicies() {}

    public static List<String> mergePlanVersionAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String planVersionAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a plan version allocation score falls in. */
    public static String classifyPlanVersionAllocation(double score) {
        if (score < 8.5) {
            return "minimal";
        }
        if (score < 88.2) {
            return "ok";
        }
        return "watch";
    }
}
