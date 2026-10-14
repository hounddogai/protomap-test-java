package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

public final class LenientConsolidationRules {
    private LenientConsolidationRules() {}

    /** Starts a lenient consolidation rule in status draft. */
    public static LenientConsolidationRule newLenientConsolidationRule(String code, String label) {
        return new LenientConsolidationRule(code, label, 0, "", 0.0, LenientConsolidationRuleStatus.DRAFT);
    }
}
