package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionReservationRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        SubmissionReservationRequiredContactEmailRule rule = new SubmissionReservationRequiredContactEmailRule("submission reservation needs this field");
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
