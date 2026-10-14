package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TieredWithholdingRulePolicies {
    private TieredWithholdingRulePolicies() {}

    public static double tieredWithholdingRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 96291.0, in order. */
    public static int tieredWithholdingRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 96291.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a tiered withholding rule score falls in. */
    public static String classifyTieredWithholdingRule(double score) {
        if (score < 15.6) {
            return "high";
        }
        if (score < 16.7) {
            return "ok";
        }
        if (score < 25.4) {
            return "low";
        }
        if (score < 99.0) {
            return "watch";
        }
        return "minimal";
    }
}
