package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseRollupRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        PeriodCloseRollupRequiredInvoiceRefRule rule = new PeriodCloseRollupRequiredInvoiceRefRule("period close rollup needs a value");
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
