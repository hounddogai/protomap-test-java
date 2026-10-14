package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingScoreMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        BillingScoreMaximumRangeRule rule = new BillingScoreMaximumRangeRule(3.5, 3771.8);
        BillingScore item = BillingScores.newBillingScore("x", "y");
        item.setMaximum(3773.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
