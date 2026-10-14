package com.acme.finance.spendctl.spendlimit.claim;

public final class TieredSpendLimitRules {
    private TieredSpendLimitRules() {}

    /** Starts a tiered spend limit rule in status planned. */
    public static TieredSpendLimitRule newTieredSpendLimitRule(String code, String name) {
        return new TieredSpendLimitRule(
                code,
                name,
                "",
                0.0,
                0.0,
                0.0,
                0.0,
                0,
                0,
                "",
                TieredSpendLimitRuleStatus.PLANNED);
    }
}
