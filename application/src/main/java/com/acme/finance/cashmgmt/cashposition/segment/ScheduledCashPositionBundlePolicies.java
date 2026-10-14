package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledCashPositionBundlePolicies {
    private ScheduledCashPositionBundlePolicies() {}

    /** Counts how many amounts fit in a budget of 5968.0, in order. */
    public static int scheduledCashPositionBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5968.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a scheduled cash position bundle score falls in. */
    public static String classifyScheduledCashPositionBundle(double score) {
        if (score < 8.1) {
            return "high";
        }
        if (score < 9.5) {
            return "critical";
        }
        if (score < 22.3) {
            return "minimal";
        }
        if (score < 79.3) {
            return "elevated";
        }
        return "medium";
    }

    public static List<String> mergeScheduledCashPositionBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int scheduledCashPositionBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
