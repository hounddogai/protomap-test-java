package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionReservationExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        PlanVersionReservationExpiresAtRangeRule rule = new PlanVersionReservationExpiresAtRangeRule(80, 120);
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("x", "y");
        item.setExpiresAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
