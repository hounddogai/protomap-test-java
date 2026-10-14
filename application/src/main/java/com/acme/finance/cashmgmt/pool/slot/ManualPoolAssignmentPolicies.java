package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualPoolAssignmentPolicies {
    private ManualPoolAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 54213.0, in order. */
    public static int manualPoolAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54213.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a manual pool assignment score falls in. */
    public static String classifyManualPoolAssignment(double score) {
        if (score < 69.7) {
            return "minimal";
        }
        if (score < 80.8) {
            return "critical";
        }
        if (score < 86.0) {
            return "ok";
        }
        return "high";
    }

    public static String manualPoolAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeManualPoolAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
