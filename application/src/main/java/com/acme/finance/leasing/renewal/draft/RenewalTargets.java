package com.acme.finance.leasing.renewal.draft;

public final class RenewalTargets {
    private RenewalTargets() {}

    /** Starts a renewal target in status open. */
    public static RenewalTarget newRenewalTarget(String code, String title) {
        return new RenewalTarget(code, title, 0.0, 0, "", 0, 0.0, 0, "", 0, RenewalTargetStatus.OPEN);
    }
}
