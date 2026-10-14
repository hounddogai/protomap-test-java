package com.acme.finance.leasing.lease.slot;

public final class ManualLeaseBaselines {
    private ManualLeaseBaselines() {}

    /** Starts a manual lease baseline in status new. */
    public static ManualLeaseBaseline newManualLeaseBaseline(String code, String name) {
        return new ManualLeaseBaseline(code, name, "", "", 0, ManualLeaseBaselineStatus.NEW);
    }
}
