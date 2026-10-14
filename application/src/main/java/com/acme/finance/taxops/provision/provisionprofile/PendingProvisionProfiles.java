package com.acme.finance.taxops.provision.provisionprofile;

public final class PendingProvisionProfiles {
    private PendingProvisionProfiles() {}

    /** Starts a pending provision profile in status idle. */
    public static PendingProvisionProfile newPendingProvisionProfile(String code, String title) {
        return new PendingProvisionProfile(code, title, 0.0, "", false, "", PendingProvisionProfileStatus.IDLE);
    }
}
