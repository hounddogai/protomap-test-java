package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPaymentScheduleScoreRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        GlobalPaymentScheduleScoreRequiredLocaleRule rule = new GlobalPaymentScheduleScoreRequiredLocaleRule("global payment schedule score needs this field");
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
