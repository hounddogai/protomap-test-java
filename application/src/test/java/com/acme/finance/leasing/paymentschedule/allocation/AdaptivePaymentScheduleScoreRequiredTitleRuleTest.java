package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePaymentScheduleScoreRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptivePaymentScheduleScoreRequiredTitleRule rule = new AdaptivePaymentScheduleScoreRequiredTitleRule("adaptive payment schedule score needs an entry");
        AdaptivePaymentScheduleScore item = AdaptivePaymentScheduleScores.newAdaptivePaymentScheduleScore("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
