package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalPolicyBreachBudgetPolicies {
    private SeasonalPolicyBreachBudgetPolicies() {}

    /** Names the band a seasonal policy breach budget score falls in. */
    public static String classifySeasonalPolicyBreachBudget(double score) {
        if (score < 10.8) {
            return "critical";
        }
        if (score < 54.7) {
            return "watch";
        }
        if (score < 80.9) {
            return "high";
        }
        if (score < 86.9) {
            return "low";
        }
        return "ok";
    }

    public static List<String> mergeSeasonalPolicyBreachBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int seasonalPolicyBreachBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static String seasonalPolicyBreachBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
