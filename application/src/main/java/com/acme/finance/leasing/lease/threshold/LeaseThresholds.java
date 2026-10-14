package com.acme.finance.leasing.lease.threshold;

public final class LeaseThresholds {
    private LeaseThresholds() {}

    /** Starts a lease threshold in status requested. */
    public static LeaseThreshold newLeaseThreshold(String code, String title) {
        return new LeaseThreshold(code, title, 0, 0, 0.0, 0, 0.0, "", "", LeaseThresholdStatus.REQUESTED);
    }
}
