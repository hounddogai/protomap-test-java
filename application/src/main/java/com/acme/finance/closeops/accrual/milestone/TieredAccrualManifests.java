package com.acme.finance.closeops.accrual.milestone;

public final class TieredAccrualManifests {
    private TieredAccrualManifests() {}

    /** Starts a tiered accrual manifest in status draft. */
    public static TieredAccrualManifest newTieredAccrualManifest(String code, String name) {
        return new TieredAccrualManifest(code, name, "", "", false, "", 0.0, TieredAccrualManifestStatus.DRAFT);
    }
}
