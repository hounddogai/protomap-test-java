package com.acme.finance.closeops.consolidation.snapshot;

public final class TieredConsolidationRules {
    private TieredConsolidationRules() {}

    /** Starts a tiered consolidation rule in status planned. */
    public static TieredConsolidationRule newTieredConsolidationRule(String code, String label) {
        return new TieredConsolidationRule(
                code,
                label,
                false,
                0,
                "",
                "",
                "",
                "",
                TieredConsolidationRuleStatus.PLANNED);
    }
}
