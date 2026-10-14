package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCreditLineScoreAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ManualCreditLineScoreAmountRangeRule rule = new ManualCreditLineScoreAmountRangeRule(5.1, 3818.5);
        ManualCreditLineScore item = ManualCreditLineScores.newManualCreditLineScore("x", "y");
        item.setAmount(3820.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
