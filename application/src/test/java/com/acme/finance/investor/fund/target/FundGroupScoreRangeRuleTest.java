package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundGroupScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        FundGroupScoreRangeRule rule = new FundGroupScoreRangeRule(9.2, 709.9);
        FundGroup item = FundGroups.newFundGroup("x", "y");
        item.setScore(711.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
