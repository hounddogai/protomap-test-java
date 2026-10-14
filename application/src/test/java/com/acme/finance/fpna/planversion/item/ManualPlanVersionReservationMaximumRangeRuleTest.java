package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPlanVersionReservationMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        ManualPlanVersionReservationMaximumRangeRule rule = new ManualPlanVersionReservationMaximumRangeRule(8.9, 3352.1);
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("x", "y");
        item.setMaximum(3353.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
