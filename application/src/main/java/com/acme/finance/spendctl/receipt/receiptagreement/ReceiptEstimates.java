package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;

public final class ReceiptEstimates {
    private ReceiptEstimates() {}

    /** Starts a receipt estimate in status requested. */
    public static ReceiptEstimate newReceiptEstimate(String code, String title) {
        return new ReceiptEstimate(
                code,
                title,
                0,
                0.0,
                0,
                false,
                0,
                new ArrayList<>(),
                "",
                false,
                "",
                ReceiptEstimateStatus.REQUESTED);
    }
}
