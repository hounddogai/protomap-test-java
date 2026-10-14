package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyReceiptAllocationRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        LegacyReceiptAllocationRetriesRangeRule rule = new LegacyReceiptAllocationRetriesRangeRule(16, 64);
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("x", "y");
        item.setRetries(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
