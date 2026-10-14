package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LeaseOverridePolicies {
    private LeaseOverridePolicies() {}

    public static List<String> mergeLeaseOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a lease override score falls in. */
    public static String classifyLeaseOverride(double score) {
        if (score < 29.6) {
            return "critical";
        }
        if (score < 64.2) {
            return "elevated";
        }
        if (score < 85.1) {
            return "minimal";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 95781.0, in order. */
    public static int leaseOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 95781.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double leaseOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
