package com.acme.finance.leasing.renewal.group;

public final class TieredRenewalGroups {
    private TieredRenewalGroups() {}

    /** Starts a tiered renewal group in status draft. */
    public static TieredRenewalGroup newTieredRenewalGroup(String code, String title) {
        return new TieredRenewalGroup(code, title, 0, "", false, "", 0, TieredRenewalGroupStatus.DRAFT);
    }
}
