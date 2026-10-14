package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientConsolidationRulePolicies {
    private LenientConsolidationRulePolicies() {}

    /** Counts how many amounts fit in a budget of 51480.0, in order. */
    public static int lenientConsolidationRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51480.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeLenientConsolidationRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a lenient consolidation rule score falls in. */
    public static String classifyLenientConsolidationRule(double score) {
        if (score < 21.2) {
            return "critical";
        }
        if (score < 49.1) {
            return "ok";
        }
        if (score < 70.3) {
            return "high";
        }
        if (score < 92.1) {
            return "watch";
        }
        return "low";
    }

    public static String lenientConsolidationRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
