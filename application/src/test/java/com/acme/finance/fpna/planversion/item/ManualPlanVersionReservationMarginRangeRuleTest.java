package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPlanVersionReservationMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ManualPlanVersionReservationMarginRangeRule rule = new ManualPlanVersionReservationMarginRangeRule(1.4, 3801.3);
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("x", "y");
        item.setMargin(3802.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
