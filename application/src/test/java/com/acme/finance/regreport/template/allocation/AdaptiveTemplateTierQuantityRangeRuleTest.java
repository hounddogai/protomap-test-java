package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateTierQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        AdaptiveTemplateTierQuantityRangeRule rule = new AdaptiveTemplateTierQuantityRangeRule(1000, 86400);
        AdaptiveTemplateTier item = AdaptiveTemplateTiers.newAdaptiveTemplateTier("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
