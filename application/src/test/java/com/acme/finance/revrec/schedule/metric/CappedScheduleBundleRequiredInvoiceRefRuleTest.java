package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleBundleRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        CappedScheduleBundleRequiredInvoiceRefRule rule = new CappedScheduleBundleRequiredInvoiceRefRule("capped schedule bundle needs an entry");
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
