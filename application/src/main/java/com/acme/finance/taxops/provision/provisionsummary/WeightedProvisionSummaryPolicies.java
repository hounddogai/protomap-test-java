package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedProvisionSummaryPolicies {
    private WeightedProvisionSummaryPolicies() {}

    public static String weightedProvisionSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int weightedProvisionSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a weighted provision summary score falls in. */
    public static String classifyWeightedProvisionSummary(double score) {
        if (score < 20.7) {
            return "high";
        }
        if (score < 22.7) {
            return "ok";
        }
        if (score < 60.3) {
            return "watch";
        }
        if (score < 61.4) {
            return "minimal";
        }
        return "medium";
    }

    public static List<String> mergeWeightedProvisionSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
