package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPlanVersionReservationRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        StrictPlanVersionReservationRevisionRangeRule rule = new StrictPlanVersionReservationRevisionRangeRule(16, 16);
        StrictPlanVersionReservation item = StrictPlanVersionReservations.newStrictPlanVersionReservation("x", "y");
        item.setRevision(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
