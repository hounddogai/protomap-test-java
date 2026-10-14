package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LeaseRecordPolicies {
    private LeaseRecordPolicies() {}

    public static List<String> mergeLeaseRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double leaseRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a lease record score falls in. */
    public static String classifyLeaseRecord(double score) {
        if (score < 8.8) {
            return "watch";
        }
        if (score < 75.8) {
            return "low";
        }
        if (score < 78.1) {
            return "medium";
        }
        if (score < 98.9) {
            return "high";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 29128.0, in order. */
    public static int leaseRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29128.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
