package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingScheduleOverridePolicies {
    private PendingScheduleOverridePolicies() {}

    public static int pendingScheduleOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a pending schedule override score falls in. */
    public static String classifyPendingScheduleOverride(double score) {
        if (score < 22.3) {
            return "critical";
        }
        if (score < 58.9) {
            return "low";
        }
        if (score < 74.5) {
            return "elevated";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 28988.0, in order. */
    public static int pendingScheduleOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28988.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergePendingScheduleOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
