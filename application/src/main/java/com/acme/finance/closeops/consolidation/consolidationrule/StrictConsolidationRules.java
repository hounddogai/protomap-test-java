package com.acme.finance.closeops.consolidation.consolidationrule;

public final class StrictConsolidationRules {
    private StrictConsolidationRules() {}

    /** Starts a strict consolidation rule in status requested. */
    public static StrictConsolidationRule newStrictConsolidationRule(String code, String title) {
        return new StrictConsolidationRule(code, title, false, 0, 0, StrictConsolidationRuleStatus.REQUESTED);
    }
}
