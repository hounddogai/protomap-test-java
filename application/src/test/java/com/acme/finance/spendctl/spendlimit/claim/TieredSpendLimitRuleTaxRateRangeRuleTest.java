package com.acme.finance.spendctl.spendlimit.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSpendLimitRuleTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        TieredSpendLimitRuleTaxRateRangeRule rule = new TieredSpendLimitRuleTaxRateRangeRule(0.3, 3552.7);
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("x", "y");
        item.setTaxRate(3554.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
