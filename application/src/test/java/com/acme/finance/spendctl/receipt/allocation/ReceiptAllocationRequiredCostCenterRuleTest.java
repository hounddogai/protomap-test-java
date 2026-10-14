package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptAllocationRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ReceiptAllocationRequiredCostCenterRule rule = new ReceiptAllocationRequiredCostCenterRule("receipt allocation needs an entry");
        ReceiptAllocation item = ReceiptAllocations.newReceiptAllocation("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
