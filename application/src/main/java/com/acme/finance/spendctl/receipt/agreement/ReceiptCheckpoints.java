package com.acme.finance.spendctl.receipt.agreement;

public final class ReceiptCheckpoints {
    private ReceiptCheckpoints() {}

    /** Starts a receipt checkpoint in status requested. */
    public static ReceiptCheckpoint newReceiptCheckpoint(String code, String title) {
        return new ReceiptCheckpoint(code, title, false, 0.0, 0, ReceiptCheckpointStatus.REQUESTED);
    }
}
