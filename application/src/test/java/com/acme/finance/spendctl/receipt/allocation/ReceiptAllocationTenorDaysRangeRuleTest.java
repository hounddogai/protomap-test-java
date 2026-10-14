package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptAllocationTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ReceiptAllocationTenorDaysRangeRule rule = new ReceiptAllocationTenorDaysRangeRule(64, 1000);
        ReceiptAllocation item = ReceiptAllocations.newReceiptAllocation("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
