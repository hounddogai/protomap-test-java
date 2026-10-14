package com.acme.finance.spendctl.receipt.receiptagreement;

public final class ReceiptMappings {
    private ReceiptMappings() {}

    /** Starts a receipt mapping in status created. */
    public static ReceiptMapping newReceiptMapping(String code, String label) {
        return new ReceiptMapping(
                code,
                label,
                0.0,
                false,
                0,
                false,
                0.0,
                false,
                "",
                "",
                0.0,
                ReceiptMappingStatus.CREATED);
    }
}
