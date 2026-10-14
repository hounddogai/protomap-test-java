package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AllocationScorePolicies {
    private AllocationScorePolicies() {}

    public static List<String> mergeAllocationScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a allocation score score falls in. */
    public static String classifyAllocationScore(double score) {
        if (score < 58.2) {
            return "ok";
        }
        if (score < 59.8) {
            return "elevated";
        }
        return "watch";
    }

    public static String allocationScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
