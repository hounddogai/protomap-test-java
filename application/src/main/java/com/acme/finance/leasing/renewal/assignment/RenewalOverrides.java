package com.acme.finance.leasing.renewal.assignment;

public final class RenewalOverrides {
    private RenewalOverrides() {}

    /** Starts a renewal override in status created. */
    public static RenewalOverride newRenewalOverride(String code, String title) {
        return new RenewalOverride(code, title, 0, 0, 0.0, 0, RenewalOverrideStatus.CREATED);
    }
}
