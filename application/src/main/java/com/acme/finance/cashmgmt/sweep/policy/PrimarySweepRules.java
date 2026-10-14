package com.acme.finance.cashmgmt.sweep.policy;

public final class PrimarySweepRules {
    private PrimarySweepRules() {}

    /** Starts a primary sweep rule in status requested. */
    public static PrimarySweepRule newPrimarySweepRule(String code, String name) {
        return new PrimarySweepRule(code, name, "", "", 0.0, 0.0, 0.0, PrimarySweepRuleStatus.REQUESTED);
    }
}
