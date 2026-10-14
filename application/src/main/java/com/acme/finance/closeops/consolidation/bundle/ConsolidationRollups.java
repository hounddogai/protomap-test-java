package com.acme.finance.closeops.consolidation.bundle;

public final class ConsolidationRollups {
    private ConsolidationRollups() {}

    /** Starts a consolidation rollup in status open. */
    public static ConsolidationRollup newConsolidationRollup(String code, String label) {
        return new ConsolidationRollup(
                code,
                label,
                "",
                "",
                "",
                0,
                false,
                0.0,
                0.0,
                0.0,
                0,
                ConsolidationRollupStatus.OPEN);
    }
}
