package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPlanVersionReservationExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ManualPlanVersionReservationExternalRefLengthRule rule = new ManualPlanVersionReservationExternalRefLengthRule(255);
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("x", "y");
        item.setExternalRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
