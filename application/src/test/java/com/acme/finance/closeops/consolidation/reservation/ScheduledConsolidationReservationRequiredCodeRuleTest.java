package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledConsolidationReservationRequiredCodeRule rule = new ScheduledConsolidationReservationRequiredCodeRule(
                "scheduled consolidation reservation needs a value");
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
