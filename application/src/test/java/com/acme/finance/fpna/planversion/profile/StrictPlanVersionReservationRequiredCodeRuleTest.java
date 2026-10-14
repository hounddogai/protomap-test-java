package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPlanVersionReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictPlanVersionReservationRequiredCodeRule rule = new StrictPlanVersionReservationRequiredCodeRule("strict plan version reservation needs an entry");
        StrictPlanVersionReservation item = StrictPlanVersionReservations.newStrictPlanVersionReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
