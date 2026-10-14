package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionReservationRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PlanVersionReservationRequiredRegionRule rule = new PlanVersionReservationRequiredRegionRule("plan version reservation needs a value");
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
