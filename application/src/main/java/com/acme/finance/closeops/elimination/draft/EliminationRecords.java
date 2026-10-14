package com.acme.finance.closeops.elimination.draft;

public final class EliminationRecords {
    private EliminationRecords() {}

    /** Starts a elimination record in status proposed. */
    public static EliminationRecord newEliminationRecord(String code, String title) {
        return new EliminationRecord(code, title, 0.0, 0.0, 0, "", EliminationRecordStatus.PROPOSED);
    }
}
