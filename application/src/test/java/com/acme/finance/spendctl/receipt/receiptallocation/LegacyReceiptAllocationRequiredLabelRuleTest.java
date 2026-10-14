package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyReceiptAllocationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyReceiptAllocationRequiredLabelRule rule = new LegacyReceiptAllocationRequiredLabelRule("legacy receipt allocation needs an entry");
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
