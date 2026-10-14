package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DistributionEstimatePolicies {
    private DistributionEstimatePolicies() {}

    public static int distributionEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a distribution estimate score falls in. */
    public static String classifyDistributionEstimate(double score) {
        if (score < 8.2) {
            return "medium";
        }
        if (score < 25.6) {
            return "elevated";
        }
        if (score < 71.9) {
            return "watch";
        }
        if (score < 86.6) {
            return "ok";
        }
        return "high";
    }

    public static List<String> mergeDistributionEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String distributionEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
