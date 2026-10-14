package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyReceiptAllocationCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        LegacyReceiptAllocationCapacityRangeRule rule = new LegacyReceiptAllocationCapacityRangeRule(16, 80);
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
