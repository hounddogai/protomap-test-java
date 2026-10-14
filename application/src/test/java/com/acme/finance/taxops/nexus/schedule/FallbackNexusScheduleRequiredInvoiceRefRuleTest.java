package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackNexusScheduleRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        FallbackNexusScheduleRequiredInvoiceRefRule rule = new FallbackNexusScheduleRequiredInvoiceRefRule("fallback nexus schedule needs this field");
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
