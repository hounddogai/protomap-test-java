package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingSubmissionReservationUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        RollingSubmissionReservationUpdatedAtRangeRule rule = new RollingSubmissionReservationUpdatedAtRangeRule(32, 120);
        RollingSubmissionReservation item = RollingSubmissionReservations.newRollingSubmissionReservation("x", "y");
        item.setUpdatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
