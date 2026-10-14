package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLimitBreachSegmentRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ScheduledLimitBreachSegmentRequiredInvoiceRefRule rule = new ScheduledLimitBreachSegmentRequiredInvoiceRefRule("scheduled limit breach segment needs a value");
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
