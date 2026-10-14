package com.acme.finance.closeops.periodclose.agreement;

public final class PeriodCloseManifests {
    private PeriodCloseManifests() {}

    /** Starts a period close manifest in status draft. */
    public static PeriodCloseManifest newPeriodCloseManifest(String code, String title) {
        return new PeriodCloseManifest(code, title, 0, 0, 0.0, "", "", PeriodCloseManifestStatus.DRAFT);
    }
}
