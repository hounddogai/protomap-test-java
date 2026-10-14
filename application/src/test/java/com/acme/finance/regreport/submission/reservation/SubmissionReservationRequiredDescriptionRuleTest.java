package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionReservationRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        SubmissionReservationRequiredDescriptionRule rule = new SubmissionReservationRequiredDescriptionRule("submission reservation needs an entry");
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
