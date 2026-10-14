package com.acme.finance.spendctl.receipt.preference;

public final class ReceiptTemplates {
    private ReceiptTemplates() {}

    /** Starts a receipt template in status requested. */
    public static ReceiptTemplate newReceiptTemplate(String code, String label) {
        return new ReceiptTemplate(code, label, 0, 0.0, 0.0, "", "", 0, "", 0.0, 0, ReceiptTemplateStatus.REQUESTED);
    }
}
