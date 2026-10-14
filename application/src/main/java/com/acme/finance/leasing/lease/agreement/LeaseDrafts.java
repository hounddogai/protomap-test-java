package com.acme.finance.leasing.lease.agreement;

public final class LeaseDrafts {
    private LeaseDrafts() {}

    /** Starts a lease draft in status requested. */
    public static LeaseDraft newLeaseDraft(String code, String title) {
        return new LeaseDraft(code, title, 0.0, 0, "", "", LeaseDraftStatus.REQUESTED);
    }
}
