package com.acme.finance.taxops.provision.checkpoint;

public final class ProvisionTiers {
    private ProvisionTiers() {}

    /** Starts a provision tier in status created. */
    public static ProvisionTier newProvisionTier(String code, String title) {
        return new ProvisionTier(code, title, "", "", 0.0, ProvisionTierStatus.CREATED);
    }
}
