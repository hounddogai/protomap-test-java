package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanReservationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        HeadcountPlanReservationCountryLengthRule rule = new HeadcountPlanReservationCountryLengthRule(32);
        HeadcountPlanReservation item = HeadcountPlanReservations.newHeadcountPlanReservation("x", "y");
        item.setCountry("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
