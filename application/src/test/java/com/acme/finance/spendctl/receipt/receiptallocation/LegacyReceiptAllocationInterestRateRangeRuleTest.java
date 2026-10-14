package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyReceiptAllocationInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        LegacyReceiptAllocationInterestRateRangeRule rule = new LegacyReceiptAllocationInterestRateRangeRule(8.7, 3267.0);
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("x", "y");
        item.setInterestRate(3268.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
