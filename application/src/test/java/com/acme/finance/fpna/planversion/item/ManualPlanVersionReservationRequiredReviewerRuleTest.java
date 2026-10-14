package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPlanVersionReservationRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        ManualPlanVersionReservationRequiredReviewerRule rule = new ManualPlanVersionReservationRequiredReviewerRule("manual plan version reservation needs an entry");
        ManualPlanVersionReservation item = ManualPlanVersionReservations.newManualPlanVersionReservation("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
