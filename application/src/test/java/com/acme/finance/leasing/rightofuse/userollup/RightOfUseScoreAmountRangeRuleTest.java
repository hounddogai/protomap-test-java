package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseScoreAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        RightOfUseScoreAmountRangeRule rule = new RightOfUseScoreAmountRangeRule(0.9, 4288.6);
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("x", "y");
        item.setAmount(4290.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
