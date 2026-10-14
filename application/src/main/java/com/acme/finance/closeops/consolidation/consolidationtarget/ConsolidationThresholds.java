package com.acme.finance.closeops.consolidation.consolidationtarget;

public final class ConsolidationThresholds {
    private ConsolidationThresholds() {}

    /** Starts a consolidation threshold in status new. */
    public static ConsolidationThreshold newConsolidationThreshold(String code, String title) {
        return new ConsolidationThreshold(code, title, 0, "", "", 0.0, 0, 0, ConsolidationThresholdStatus.NEW);
    }
}
