package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLimitBreachSegmentInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        ScheduledLimitBreachSegmentInvoiceRefLengthRule rule = new ScheduledLimitBreachSegmentInvoiceRefLengthRule(255);
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("x", "y");
        item.setInvoiceRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
