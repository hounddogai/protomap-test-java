package com.acme.finance.closeops.consolidation.metric;

public final class CappedConsolidationRecords {
    private CappedConsolidationRecords() {}

    /** Starts a capped consolidation record in status proposed. */
    public static CappedConsolidationRecord newCappedConsolidationRecord(String code, String label) {
        return new CappedConsolidationRecord(code, label, 0, "", 0.0, "", CappedConsolidationRecordStatus.PROPOSED);
    }
}
