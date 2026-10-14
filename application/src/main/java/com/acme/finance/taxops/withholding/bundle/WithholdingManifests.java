package com.acme.finance.taxops.withholding.bundle;

public final class WithholdingManifests {
    private WithholdingManifests() {}

    /** Starts a withholding manifest in status new. */
    public static WithholdingManifest newWithholdingManifest(String code, String title) {
        return new WithholdingManifest(code, title, 0, 0.0, "", "", 0.0, 0, "", WithholdingManifestStatus.NEW);
    }
}
