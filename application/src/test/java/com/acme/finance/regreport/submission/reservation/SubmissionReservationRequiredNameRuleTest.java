package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionReservationRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SubmissionReservationRequiredNameRule rule = new SubmissionReservationRequiredNameRule("submission reservation needs an entry");
        SubmissionReservation item = SubmissionReservations.newSubmissionReservation("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
