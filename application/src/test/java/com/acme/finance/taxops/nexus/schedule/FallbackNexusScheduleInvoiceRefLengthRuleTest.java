package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackNexusScheduleInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        FallbackNexusScheduleInvoiceRefLengthRule rule = new FallbackNexusScheduleInvoiceRefLengthRule(16);
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("x", "y");
        item.setInvoiceRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
