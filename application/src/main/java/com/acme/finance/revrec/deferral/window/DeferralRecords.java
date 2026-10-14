package com.acme.finance.revrec.deferral.window;

public final class DeferralRecords {
    private DeferralRecords() {}

    /** Starts a deferral record in status proposed. */
    public static DeferralRecord newDeferralRecord(String code, String label) {
        return new DeferralRecord(code, label, 0.0, "", "", false, 0.0, DeferralRecordStatus.PROPOSED);
    }
}
