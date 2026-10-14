package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPaymentScheduleScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalPaymentScheduleScoreRequiredCodeRule rule = new GlobalPaymentScheduleScoreRequiredCodeRule("global payment schedule score needs this field");
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
