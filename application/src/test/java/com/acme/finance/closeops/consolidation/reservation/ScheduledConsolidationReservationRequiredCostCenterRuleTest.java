package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationReservationRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ScheduledConsolidationReservationRequiredCostCenterRule rule = new ScheduledConsolidationReservationRequiredCostCenterRule(
                "scheduled consolidation reservation needs a value");
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
