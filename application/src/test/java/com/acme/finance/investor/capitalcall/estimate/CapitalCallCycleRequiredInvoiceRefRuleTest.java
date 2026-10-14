package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallCycleRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        CapitalCallCycleRequiredInvoiceRefRule rule = new CapitalCallCycleRequiredInvoiceRefRule("capital call cycle needs an entry");
        CapitalCallCycle item = CapitalCallCycles.newCapitalCallCycle("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
