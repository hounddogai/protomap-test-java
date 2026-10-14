package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPlanVersionReservationCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ManualPlanVersionReservationCreatedAtRangeRule rule = new ManualPlanVersionReservationCreatedAtRangeRule(64, 1000);
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
