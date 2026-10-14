package com.acme.finance.closeops.consolidation.cycle;

public final class ConsolidationCycles {
    private ConsolidationCycles() {}

    /** Starts a consolidation cycle in status open. */
    public static ConsolidationCycle newConsolidationCycle(String code, String label) {
        return new ConsolidationCycle(code, label, "", 0.0, "", 0, 0.0, 0, 0.0, 0, ConsolidationCycleStatus.OPEN);
    }
}
