package com.acme.finance.spendctl.receipt.baseline;

public final class ReceiptBaselines {
    private ReceiptBaselines() {}

    /** Starts a receipt baseline in status planned. */
    public static ReceiptBaseline newReceiptBaseline(String code, String label) {
        return new ReceiptBaseline(code, label, 0, 0, 0, 0.0, 0, ReceiptBaselineStatus.PLANNED);
    }
}
