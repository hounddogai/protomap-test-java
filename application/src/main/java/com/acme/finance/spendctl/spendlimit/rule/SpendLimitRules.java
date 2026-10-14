package com.acme.finance.spendctl.spendlimit.rule;

import java.util.HashMap;

public final class SpendLimitRules {
    private SpendLimitRules() {}

    /** Starts a spend limit rule in status open. */
    public static SpendLimitRule newSpendLimitRule(String code, String name) {
        return new SpendLimitRule(
                code,
                name,
                "",
                0,
                "",
                0,
                "",
                false,
                0,
                new HashMap<>(),
                0,
                SpendLimitRuleStatus.OPEN);
    }
}
