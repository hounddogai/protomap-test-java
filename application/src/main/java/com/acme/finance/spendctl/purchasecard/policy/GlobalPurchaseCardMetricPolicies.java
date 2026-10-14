package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPurchaseCardMetricPolicies {
    private GlobalPurchaseCardMetricPolicies() {}

    public static int globalPurchaseCardMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeGlobalPurchaseCardMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global purchase card metric score falls in. */
    public static String classifyGlobalPurchaseCardMetric(double score) {
        if (score < 30.3) {
            return "ok";
        }
        if (score < 55.5) {
            return "elevated";
        }
        if (score < 97.9) {
            return "minimal";
        }
        return "low";
    }

    public static double globalPurchaseCardMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
