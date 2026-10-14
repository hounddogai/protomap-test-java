package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyReceiptAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyReceiptAllocationCodeLengthRule rule = new LegacyReceiptAllocationCodeLengthRule(120);
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
