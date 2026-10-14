package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallOverridePolicies {
    private CapitalCallOverridePolicies() {}

    /** Names the band a capital call override score falls in. */
    public static String classifyCapitalCallOverride(double score) {
        if (score < 15.2) {
            return "low";
        }
        if (score < 71.2) {
            return "elevated";
        }
        if (score < 96.1) {
            return "medium";
        }
        return "minimal";
    }

    public static double capitalCallOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeCapitalCallOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
