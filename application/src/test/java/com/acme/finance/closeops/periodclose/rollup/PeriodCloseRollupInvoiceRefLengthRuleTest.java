package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseRollupInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        PeriodCloseRollupInvoiceRefLengthRule rule = new PeriodCloseRollupInvoiceRefLengthRule(32);
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("x", "y");
        item.setInvoiceRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
