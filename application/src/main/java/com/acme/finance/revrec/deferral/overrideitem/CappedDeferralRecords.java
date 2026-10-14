package com.acme.finance.revrec.deferral.overrideitem;

public final class CappedDeferralRecords {
    private CappedDeferralRecords() {}

    /** Starts a capped deferral record in status idle. */
    public static CappedDeferralRecord newCappedDeferralRecord(String code, String title) {
        return new CappedDeferralRecord(code, title, 0.0, 0.0, "", "", 0.0, 0, CappedDeferralRecordStatus.IDLE);
    }
}
