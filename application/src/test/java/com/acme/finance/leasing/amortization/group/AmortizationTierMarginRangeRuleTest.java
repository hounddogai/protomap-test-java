package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationTierMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        AmortizationTierMarginRangeRule rule = new AmortizationTierMarginRangeRule(4.5, 2909.7);
        AmortizationTier item = AmortizationTiers.newAmortizationTier("x", "y");
        item.setMargin(2911.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
