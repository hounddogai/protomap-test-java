package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BillingScoreCodeLengthRule rule = new BillingScoreCodeLengthRule(32);
        BillingScore item = BillingScores.newBillingScore("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
