package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingScoreLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BillingScoreLabelLengthRule rule = new BillingScoreLabelLengthRule(64);
        BillingScore item = BillingScores.newBillingScore("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
