package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualRenewalForecastPolicies {
    private ManualRenewalForecastPolicies() {}

    /** Counts how many amounts fit in a budget of 22198.0, in order. */
    public static int manualRenewalForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22198.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a manual renewal forecast score falls in. */
    public static String classifyManualRenewalForecast(double score) {
        if (score < 30.8) {
            return "high";
        }
        if (score < 37.0) {
            return "medium";
        }
        if (score < 51.9) {
            return "ok";
        }
        return "low";
    }

    public static int manualRenewalForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static List<String> mergeManualRenewalForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
