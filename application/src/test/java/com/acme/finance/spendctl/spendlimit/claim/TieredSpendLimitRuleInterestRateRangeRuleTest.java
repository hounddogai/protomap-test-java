package com.acme.finance.spendctl.spendlimit.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSpendLimitRuleInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        TieredSpendLimitRuleInterestRateRangeRule rule = new TieredSpendLimitRuleInterestRateRangeRule(1.8, 1963.3);
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("x", "y");
        item.setInterestRate(1964.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
