package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingSubmissionReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingSubmissionReservationRequiredCodeRule rule = new RollingSubmissionReservationRequiredCodeRule("rolling submission reservation needs an entry");
        RollingSubmissionReservation item = RollingSubmissionReservations.newRollingSubmissionReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
