package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPlanVersionReservationVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        StrictPlanVersionReservationVersionRangeRule rule = new StrictPlanVersionReservationVersionRangeRule(64, 3600);
        StrictPlanVersionReservation item = StrictPlanVersionReservations.newStrictPlanVersionReservation("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
