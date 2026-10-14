package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationReservationCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ScheduledConsolidationReservationCostCenterLengthRule rule = new ScheduledConsolidationReservationCostCenterLengthRule(120);
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("x", "y");
        item.setCostCenter("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
