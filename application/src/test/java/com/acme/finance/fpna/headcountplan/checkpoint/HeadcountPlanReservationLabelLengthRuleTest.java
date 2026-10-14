package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanReservationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        HeadcountPlanReservationLabelLengthRule rule = new HeadcountPlanReservationLabelLengthRule(64);
        HeadcountPlanReservation item = HeadcountPlanReservations.newHeadcountPlanReservation("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
