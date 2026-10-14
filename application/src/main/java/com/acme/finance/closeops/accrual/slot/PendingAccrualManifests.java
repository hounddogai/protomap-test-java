package com.acme.finance.closeops.accrual.slot;

public final class PendingAccrualManifests {
    private PendingAccrualManifests() {}

    /** Starts a pending accrual manifest in status proposed. */
    public static PendingAccrualManifest newPendingAccrualManifest(String code, String title) {
        return new PendingAccrualManifest(
                code,
                title,
                "",
                0.0,
                0.0,
                "",
                0.0,
                0.0,
                0.0,
                "",
                PendingAccrualManifestStatus.PROPOSED);
    }
}
