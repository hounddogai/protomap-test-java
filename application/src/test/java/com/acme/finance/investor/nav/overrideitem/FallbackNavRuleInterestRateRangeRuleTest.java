package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackNavRuleInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        FallbackNavRuleInterestRateRangeRule rule = new FallbackNavRuleInterestRateRangeRule(9.1, 3689.2);
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("x", "y");
        item.setInterestRate(3690.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
