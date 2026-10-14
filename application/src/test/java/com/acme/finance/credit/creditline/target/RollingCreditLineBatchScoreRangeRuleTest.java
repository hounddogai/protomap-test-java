package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingCreditLineBatchScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        RollingCreditLineBatchScoreRangeRule rule = new RollingCreditLineBatchScoreRangeRule(0.1, 2147.7);
        RollingCreditLineBatch item = RollingCreditLineBatches.newRollingCreditLineBatch("x", "y");
        item.setScore(2149.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
