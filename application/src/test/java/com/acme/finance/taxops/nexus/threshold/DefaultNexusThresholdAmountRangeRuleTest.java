package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNexusThresholdAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        DefaultNexusThresholdAmountRangeRule rule = new DefaultNexusThresholdAmountRangeRule(6.5, 736.9);
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("x", "y");
        item.setAmount(738.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
