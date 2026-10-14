package com.acme.finance.spendctl.receipt.review;

public final class ReceiptDigests {
    private ReceiptDigests() {}

    /** Starts a receipt digest in status requested. */
    public static ReceiptDigest newReceiptDigest(String code, String label) {
        return new ReceiptDigest(code, label, "", "", 0, 0, "", 0, 0.0, 0.0, 0, ReceiptDigestStatus.REQUESTED);
    }
}
