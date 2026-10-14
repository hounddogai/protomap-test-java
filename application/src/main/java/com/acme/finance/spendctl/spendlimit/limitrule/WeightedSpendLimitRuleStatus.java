package com.acme.finance.spendctl.spendlimit.limitrule;

/** Where a weighted spend limit rule is in its life cycle. */
public enum WeightedSpendLimitRuleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WeightedSpendLimitRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
