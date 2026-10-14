package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimarySweepRulePolicies {
    private PrimarySweepRulePolicies() {}

    /** Counts how many amounts fit in a budget of 36108.0, in order. */
    public static int primarySweepRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 36108.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergePrimarySweepRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a primary sweep rule score falls in. */
    public static String classifyPrimarySweepRule(double score) {
        if (score < 28.8) {
            return "ok";
        }
        if (score < 79.0) {
            return "medium";
        }
        if (score < 90.3) {
            return "low";
        }
        return "minimal";
    }
}
