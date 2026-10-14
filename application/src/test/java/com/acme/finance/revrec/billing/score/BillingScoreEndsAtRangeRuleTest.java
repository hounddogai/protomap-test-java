package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingScoreEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        BillingScoreEndsAtRangeRule rule = new BillingScoreEndsAtRangeRule(80, 1000);
        BillingScore item = BillingScores.newBillingScore("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
