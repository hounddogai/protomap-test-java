package com.acme.finance.closeops.consolidation.rule;

public final class ConsolidationRules {
    private ConsolidationRules() {}

    /** Starts a consolidation rule in status requested. */
    public static ConsolidationRule newConsolidationRule(String code, String label) {
        return new ConsolidationRule(code, label, 0, 0.0, 0.0, 0, ConsolidationRuleStatus.REQUESTED);
    }
}
