package com.acme.finance.closeops.consolidation.target;

public final class ConsolidationTargets {
    private ConsolidationTargets() {}

    /** Starts a consolidation target in status new. */
    public static ConsolidationTarget newConsolidationTarget(String code, String title) {
        return new ConsolidationTarget(code, title, "", 0, 0, "", ConsolidationTargetStatus.NEW);
    }
}
