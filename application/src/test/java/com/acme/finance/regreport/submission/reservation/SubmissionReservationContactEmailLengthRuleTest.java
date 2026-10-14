package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionReservationContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        SubmissionReservationContactEmailLengthRule rule = new SubmissionReservationContactEmailLengthRule(1000);
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("x", "y");
        item.setContactEmail("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
