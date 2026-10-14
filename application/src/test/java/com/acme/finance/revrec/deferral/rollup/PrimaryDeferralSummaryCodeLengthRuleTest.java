package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryDeferralSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryDeferralSummaryCodeLengthRule rule = new PrimaryDeferralSummaryCodeLengthRule(16);
        PrimaryDeferralSummary item = PrimaryDeferralSummaries.newPrimaryDeferralSummary("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
