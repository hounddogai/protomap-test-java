package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationBaselineRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        LegacyAllocationBaselineRequiredInvoiceRefRule rule = new LegacyAllocationBaselineRequiredInvoiceRefRule("legacy allocation baseline needs an entry");
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
