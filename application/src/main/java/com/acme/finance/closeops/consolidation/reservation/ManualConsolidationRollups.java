package com.acme.finance.closeops.consolidation.reservation;

public final class ManualConsolidationRollups {
    private ManualConsolidationRollups() {}

    /** Starts a manual consolidation rollup in status created. */
    public static ManualConsolidationRollup newManualConsolidationRollup(String code, String label) {
        return new ManualConsolidationRollup(code, label, false, 0, "", ManualConsolidationRollupStatus.CREATED);
    }
}
