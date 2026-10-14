package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

public final class GlobalConsolidationRollups {
    private GlobalConsolidationRollups() {}

    /** Starts a global consolidation rollup in status open. */
    public static GlobalConsolidationRollup newGlobalConsolidationRollup(String code, String title) {
        return new GlobalConsolidationRollup(code, title, 0, "", "", 0.0, "", 0, GlobalConsolidationRollupStatus.OPEN);
    }
}
