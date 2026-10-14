package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationBaselineInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        LegacyAllocationBaselineInvoiceRefLengthRule rule = new LegacyAllocationBaselineInvoiceRefLengthRule(64);
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("x", "y");
        item.setInvoiceRef("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
