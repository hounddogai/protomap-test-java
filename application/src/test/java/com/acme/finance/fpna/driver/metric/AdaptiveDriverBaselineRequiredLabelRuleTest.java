package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDriverBaselineRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveDriverBaselineRequiredLabelRule rule = new AdaptiveDriverBaselineRequiredLabelRule("adaptive driver baseline needs this field");
        AdaptiveDriverBaseline item = AdaptiveDriverBaselines.newAdaptiveDriverBaseline("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
