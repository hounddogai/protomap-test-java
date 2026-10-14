package com.acme.finance.spendctl.receipt.rule;

public final class ReceiptManifests {
    private ReceiptManifests() {}

    /** Starts a receipt manifest in status created. */
    public static ReceiptManifest newReceiptManifest(String code, String name) {
        return new ReceiptManifest(code, name, 0.0, 0.0, "", false, false, "", ReceiptManifestStatus.CREATED);
    }
}
