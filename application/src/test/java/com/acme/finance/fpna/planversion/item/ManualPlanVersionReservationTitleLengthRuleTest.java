package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPlanVersionReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ManualPlanVersionReservationTitleLengthRule rule = new ManualPlanVersionReservationTitleLengthRule(3600);
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
