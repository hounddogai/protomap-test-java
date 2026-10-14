package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledLimitBreachEntryPolicies {
    private ScheduledLimitBreachEntryPolicies() {}

    /** Names the band a scheduled limit breach entry score falls in. */
    public static String classifyScheduledLimitBreachEntry(double score) {
        if (score < 14.6) {
            return "elevated";
        }
        if (score < 45.8) {
            return "watch";
        }
        if (score < 60.0) {
            return "ok";
        }
        if (score < 88.0) {
            return "medium";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 89632.0, in order. */
    public static int scheduledLimitBreachEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89632.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeScheduledLimitBreachEntryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
