package com.acme.finance.spendctl.receipt.quota;

public final class PrimaryReceiptManifests {
    private PrimaryReceiptManifests() {}

    /** Starts a primary receipt manifest in status open. */
    public static PrimaryReceiptManifest newPrimaryReceiptManifest(String code, String label) {
        return new PrimaryReceiptManifest(code, label, "", 0.0, "", PrimaryReceiptManifestStatus.OPEN);
    }
}
