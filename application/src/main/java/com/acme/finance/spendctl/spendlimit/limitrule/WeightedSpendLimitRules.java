package com.acme.finance.spendctl.spendlimit.limitrule;

public final class WeightedSpendLimitRules {
    private WeightedSpendLimitRules() {}

    /** Starts a weighted spend limit rule in status proposed. */
    public static WeightedSpendLimitRule newWeightedSpendLimitRule(String code, String label) {
        return new WeightedSpendLimitRule(code, label, 0, 0.0, "", 0, 0, false, WeightedSpendLimitRuleStatus.PROPOSED);
    }
}
