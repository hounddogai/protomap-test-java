package com.acme.finance.spendctl.receipt.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptAllocationRules {
    private ReceiptAllocationRules() {}

    public static ReceiptAllocationValidator defaultReceiptAllocationValidator() {
        return new ReceiptAllocationValidator(
                new ArrayList<>(List.of(
                        new ReceiptAllocationTenorDaysRangeRule(32, 3600),
                        new ReceiptAllocationAllowedReviewerRule(new ArrayList<>(List.of("manual", "primary", "lenient"))),
                        new ReceiptAllocationRequiredReviewerRule("receipt allocation needs this field"),
                        new ReceiptAllocationRequiredCostCenterRule("receipt allocation needs an entry"))));
    }
}
