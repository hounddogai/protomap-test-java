package com.acme.finance.closeops.consolidation.consolidationrule;

public final class ConsolidationRecords {
    private ConsolidationRecords() {}

    /** Starts a consolidation record in status proposed. */
    public static ConsolidationRecord newConsolidationRecord(String code, String title) {
        return new ConsolidationRecord(code, title, 0, 0.0, 0.0, "", 0, 0.0, ConsolidationRecordStatus.PROPOSED);
    }
}
