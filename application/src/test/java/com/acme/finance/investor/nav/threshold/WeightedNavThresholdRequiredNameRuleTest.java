package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedNavThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WeightedNavThresholdRequiredNameRule rule = new WeightedNavThresholdRequiredNameRule("weighted nav threshold needs this field");
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
