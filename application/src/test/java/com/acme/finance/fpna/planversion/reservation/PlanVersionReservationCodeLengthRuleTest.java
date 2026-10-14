package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PlanVersionReservationCodeLengthRule rule = new PlanVersionReservationCodeLengthRule(120);
        PlanVersionReservation item = PlanVersionReservations.newPlanVersionReservation("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
