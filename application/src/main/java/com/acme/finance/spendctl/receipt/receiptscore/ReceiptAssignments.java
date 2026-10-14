package com.acme.finance.spendctl.receipt.receiptscore;

public final class ReceiptAssignments {
    private ReceiptAssignments() {}

    /** Starts a receipt assignment in status idle. */
    public static ReceiptAssignment newReceiptAssignment(String code, String title) {
        return new ReceiptAssignment(code, title, 0.0, 0.0, 0, "", ReceiptAssignmentStatus.IDLE);
    }
}
