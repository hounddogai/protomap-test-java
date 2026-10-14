package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPaymentScheduleScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalPaymentScheduleScoreCodeLengthRule rule = new GlobalPaymentScheduleScoreCodeLengthRule(64);
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
