package com.acme.finance.closeops.accrual.manifest;

public final class AccrualManifests {
    private AccrualManifests() {}

    /** Starts a accrual manifest in status idle. */
    public static AccrualManifest newAccrualManifest(String code, String title) {
        return new AccrualManifest(code, title, 0.0, 0, 0, 0, "", 0, "", 0.0, AccrualManifestStatus.IDLE);
    }
}
