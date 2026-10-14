package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualScheduleRulePolicies {
    private ManualScheduleRulePolicies() {}

    /** Counts how many amounts fit in a budget of 20989.0, in order. */
    public static int manualScheduleRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20989.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a manual schedule rule score falls in. */
    public static String classifyManualScheduleRule(double score) {
        if (score < 23.7) {
            return "low";
        }
        if (score < 51.6) {
            return "elevated";
        }
        if (score < 69.4) {
            return "high";
        }
        if (score < 71.6) {
            return "medium";
        }
        return "ok";
    }

    public static List<String> mergeManualScheduleRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
