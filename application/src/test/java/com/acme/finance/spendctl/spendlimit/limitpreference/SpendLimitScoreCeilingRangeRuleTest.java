package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitScoreCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        SpendLimitScoreCeilingRangeRule rule = new SpendLimitScoreCeilingRangeRule(0.3, 3097.8);
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("x", "y");
        item.setCeiling(3099.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
