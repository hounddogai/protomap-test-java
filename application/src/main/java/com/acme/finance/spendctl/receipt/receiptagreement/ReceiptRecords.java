package com.acme.finance.spendctl.receipt.receiptagreement;

public final class ReceiptRecords {
    private ReceiptRecords() {}

    /** Starts a receipt record in status planned. */
    public static ReceiptRecord newReceiptRecord(String code, String label) {
        return new ReceiptRecord(code, label, "", "", 0.0, "", 0, 0.0, "", "", ReceiptRecordStatus.PLANNED);
    }
}
