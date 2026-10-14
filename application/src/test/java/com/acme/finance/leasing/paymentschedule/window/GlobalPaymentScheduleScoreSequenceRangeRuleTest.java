package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPaymentScheduleScoreSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        GlobalPaymentScheduleScoreSequenceRangeRule rule = new GlobalPaymentScheduleScoreSequenceRangeRule(120, 255);
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
