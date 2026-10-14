package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualFundMappingPolicies {
    private ManualFundMappingPolicies() {}

    /** Counts how many amounts fit in a budget of 48998.0, in order. */
    public static int manualFundMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48998.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a manual fund mapping score falls in. */
    public static String classifyManualFundMapping(double score) {
        if (score < 14.3) {
            return "medium";
        }
        if (score < 79.9) {
            return "high";
        }
        return "elevated";
    }

    public static int manualFundMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeManualFundMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
