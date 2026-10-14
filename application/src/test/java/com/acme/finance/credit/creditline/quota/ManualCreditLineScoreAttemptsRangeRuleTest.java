package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCreditLineScoreAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ManualCreditLineScoreAttemptsRangeRule rule = new ManualCreditLineScoreAttemptsRangeRule(32, 1000);
        ManualCreditLineScore item = ManualCreditLineScores.newManualCreditLineScore("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
