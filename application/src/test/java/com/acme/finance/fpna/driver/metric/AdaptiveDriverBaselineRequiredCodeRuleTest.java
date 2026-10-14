package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDriverBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveDriverBaselineRequiredCodeRule rule = new AdaptiveDriverBaselineRequiredCodeRule("adaptive driver baseline needs an entry");
        AdaptiveDriverBaseline item = AdaptiveDriverBaselines.newAdaptiveDriverBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
