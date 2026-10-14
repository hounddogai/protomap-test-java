package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalPeriodCloseRecordPolicies {
    private SeasonalPeriodCloseRecordPolicies() {}

    public static List<String> mergeSeasonalPeriodCloseRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 3016.0, in order. */
    public static int seasonalPeriodCloseRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3016.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double seasonalPeriodCloseRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
