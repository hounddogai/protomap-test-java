package com.acme.finance.leasing.renewal.schedule;

public final class RenewalThresholds {
    private RenewalThresholds() {}

    /** Starts a renewal threshold in status open. */
    public static RenewalThreshold newRenewalThreshold(String code, String title) {
        return new RenewalThreshold(code, title, 0.0, 0, 0.0, "", "", "", RenewalThresholdStatus.OPEN);
    }
}
