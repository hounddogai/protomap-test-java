package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public final class PendingReceiptAllocationRules {
    private PendingReceiptAllocationRules() {}

    public static PendingReceiptAllocationValidator defaultPendingReceiptAllocationValidator() {
        return new PendingReceiptAllocationValidator(
                new ArrayList<>(List.of(
                        new PendingReceiptAllocationCodeLengthRule(1000),
                        new PendingReceiptAllocationRequiredTitleRule("pending receipt allocation needs this field"),
                        new PendingReceiptAllocationTenorDaysRangeRule(64, 86400),
                        new PendingReceiptAllocationGraceDaysRangeRule(32, 1000))));
    }
}
