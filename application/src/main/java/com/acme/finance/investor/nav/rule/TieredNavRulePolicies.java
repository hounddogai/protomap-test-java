package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredNavRulePolicies {
    private TieredNavRulePolicies() {}

    /** Names the band a tiered nav rule score falls in. */
    public static String classifyTieredNavRule(double score) {
        if (score < 29.9) {
            return "watch";
        }
        if (score < 61.5) {
            return "critical";
        }
        if (score < 85.9) {
            return "high";
        }
        return "ok";
    }

    public static List<String> mergeTieredNavRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 24911.0, in order. */
    public static int tieredNavRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24911.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int tieredNavRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
