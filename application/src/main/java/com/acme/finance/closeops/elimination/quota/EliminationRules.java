package com.acme.finance.closeops.elimination.quota;

public final class EliminationRules {
    private EliminationRules() {}

    /** Starts a elimination rule in status proposed. */
    public static EliminationRule newEliminationRule(String code, String name) {
        return new EliminationRule(code, name, 0, false, false, "", 0, 0.0, 0.0, "", 0, EliminationRuleStatus.PROPOSED);
    }
}
