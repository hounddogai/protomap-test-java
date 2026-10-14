package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionReservationCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        PlanVersionReservationCostRangeRule rule = new PlanVersionReservationCostRangeRule(1.4, 234.1);
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("x", "y");
        item.setCost(235.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
