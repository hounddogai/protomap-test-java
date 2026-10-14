package com.acme.finance.closeops.consolidation.review;

public final class ConsolidationAdjustments {
    private ConsolidationAdjustments() {}

    /** Starts a consolidation adjustment in status idle. */
    public static ConsolidationAdjustment newConsolidationAdjustment(String code, String title) {
        return new ConsolidationAdjustment(code, title, 0.0, 0, "", 0, ConsolidationAdjustmentStatus.IDLE);
    }
}
