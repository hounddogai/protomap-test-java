package com.acme.finance.taxops.provision.profile;

public final class ProvisionProfiles {
    private ProvisionProfiles() {}

    /** Starts a provision profile in status open. */
    public static ProvisionProfile newProvisionProfile(String code, String label) {
        return new ProvisionProfile(code, label, 0.0, "", "", "", ProvisionProfileStatus.OPEN);
    }
}
