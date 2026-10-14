package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralRuleSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        DeferralRuleSummaryLengthRule rule = new DeferralRuleSummaryLengthRule(1000);
        DeferralRule item = DeferralRules.newDeferralRule("x", "y");
        item.setSummary("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
