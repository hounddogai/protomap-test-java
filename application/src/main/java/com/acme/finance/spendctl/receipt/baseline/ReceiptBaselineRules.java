package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptBaselineRules {
    private ReceiptBaselineRules() {}

    public static ReceiptBaselineValidator defaultReceiptBaselineValidator() {
        return new ReceiptBaselineValidator(
                new ArrayList<>(List.of(
                        new ReceiptBaselineLabelLengthRule(86400),
                        new ReceiptBaselineRetriesRangeRule(32, 3600),
                        new ReceiptBaselineValueDateRangeRule(32, 1000),
                        new ReceiptBaselineThresholdRangeRule(1.4, 647.8),
                        new ReceiptBaselineAllowedLabelRule(new ArrayList<>(List.of("tiered", "rolling", "strict"))),
                        new ReceiptBaselineCodePrefixRule("Q"))));
    }
}
