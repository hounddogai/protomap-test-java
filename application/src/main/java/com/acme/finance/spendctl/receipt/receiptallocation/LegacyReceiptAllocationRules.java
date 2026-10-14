package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public final class LegacyReceiptAllocationRules {
    private LegacyReceiptAllocationRules() {}

    public static LegacyReceiptAllocationValidator defaultLegacyReceiptAllocationValidator() {
        return new LegacyReceiptAllocationValidator(
                new ArrayList<>(List.of(
                        new LegacyReceiptAllocationRequiredLabelRule("legacy receipt allocation needs this field"),
                        new LegacyReceiptAllocationRetriesRangeRule(32, 86400),
                        new LegacyReceiptAllocationCapacityRangeRule(255, 1000),
                        new LegacyReceiptAllocationInterestRateRangeRule(0.5, 4521.1),
                        new LegacyReceiptAllocationLabelLengthRule(86400),
                        new LegacyReceiptAllocationCodeLengthRule(1000))));
    }
}
