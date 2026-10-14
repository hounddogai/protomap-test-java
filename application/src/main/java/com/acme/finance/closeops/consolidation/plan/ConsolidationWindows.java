package com.acme.finance.closeops.consolidation.plan;

public final class ConsolidationWindows {
    private ConsolidationWindows() {}

    /** Starts a consolidation window in status created. */
    public static ConsolidationWindow newConsolidationWindow(String code, String label) {
        return new ConsolidationWindow(
                code,
                label,
                0,
                0,
                0,
                0,
                false,
                "",
                0,
                "",
                0.0,
                ConsolidationWindowStatus.CREATED);
    }
}
