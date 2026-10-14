package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardMetricPolicies {
    private PurchaseCardMetricPolicies() {}

    public static int purchaseCardMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a purchase card metric score falls in. */
    public static String classifyPurchaseCardMetric(double score) {
        if (score < 60.2) {
            return "critical";
        }
        if (score < 62.0) {
            return "ok";
        }
        return "high";
    }

    public static List<String> mergePurchaseCardMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double purchaseCardMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
