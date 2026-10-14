package com.acme.finance.investor.allocation.rule;

public final class RegionalAllocationRules {
    private RegionalAllocationRules() {}

    /** Starts a regional allocation rule in status open. */
    public static RegionalAllocationRule newRegionalAllocationRule(String code, String name) {
        return new RegionalAllocationRule(code, name, "", "", 0.0, "", RegionalAllocationRuleStatus.OPEN);
    }
}
