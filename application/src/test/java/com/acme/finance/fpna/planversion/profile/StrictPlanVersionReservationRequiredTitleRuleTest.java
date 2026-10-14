package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPlanVersionReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictPlanVersionReservationRequiredTitleRule rule = new StrictPlanVersionReservationRequiredTitleRule("strict plan version reservation needs an entry");
        StrictPlanVersionReservation item = StrictPlanVersionReservations.newStrictPlanVersionReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
