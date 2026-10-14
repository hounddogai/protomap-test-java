package com.acme.finance.spendctl.receipt.notice;

public final class DefaultReceiptTemplates {
    private DefaultReceiptTemplates() {}

    /** Starts a default receipt template in status requested. */
    public static DefaultReceiptTemplate newDefaultReceiptTemplate(String code, String label) {
        return new DefaultReceiptTemplate(code, label, 0, "", "", 0, DefaultReceiptTemplateStatus.REQUESTED);
    }
}
