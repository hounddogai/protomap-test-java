package com.acme.finance.leasing.renewal.entry;

public final class RenewalGroups {
    private RenewalGroups() {}

    /** Starts a renewal group in status created. */
    public static RenewalGroup newRenewalGroup(String code, String title) {
        return new RenewalGroup(code, title, 0.0, 0.0, "", 0, RenewalGroupStatus.CREATED);
    }
}
