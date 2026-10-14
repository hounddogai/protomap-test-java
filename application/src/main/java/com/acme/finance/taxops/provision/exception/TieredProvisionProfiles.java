package com.acme.finance.taxops.provision.exception;

public final class TieredProvisionProfiles {
    private TieredProvisionProfiles() {}

    /** Starts a tiered provision profile in status created. */
    public static TieredProvisionProfile newTieredProvisionProfile(String code, String label) {
        return new TieredProvisionProfile(code, label, "", 0, 0, 0.0, "", TieredProvisionProfileStatus.CREATED);
    }
}
