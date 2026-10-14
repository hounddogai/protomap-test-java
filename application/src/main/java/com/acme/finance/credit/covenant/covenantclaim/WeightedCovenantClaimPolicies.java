package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedCovenantClaimPolicies {
    private WeightedCovenantClaimPolicies() {}

    public static List<String> mergeWeightedCovenantClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int weightedCovenantClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a weighted covenant claim score falls in. */
    public static String classifyWeightedCovenantClaim(double score) {
        if (score < 62.4) {
            return "critical";
        }
        if (score < 71.9) {
            return "elevated";
        }
        if (score < 91.6) {
            return "medium";
        }
        return "watch";
    }

    public static String weightedCovenantClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
