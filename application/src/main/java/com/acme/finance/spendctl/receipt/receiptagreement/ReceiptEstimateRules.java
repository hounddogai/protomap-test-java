package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptEstimateRules {
    private ReceiptEstimateRules() {}

    public static ReceiptEstimateValidator defaultReceiptEstimateValidator() {
        return new ReceiptEstimateValidator(
                new ArrayList<>(List.of(
                        new ReceiptEstimateRequiredTitleRule("receipt estimate needs an entry"),
                        new ReceiptEstimateRequiredLabelRule("receipt estimate needs this field"),
                        new ReceiptEstimateBookingDateRangeRule(120, 120))));
    }
}
