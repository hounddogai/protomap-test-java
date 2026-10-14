package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedTemplateDigestWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        WeightedTemplateDigestWeightRangeRule rule = new WeightedTemplateDigestWeightRangeRule(2.6, 1711.7);
        WeightedTemplateDigest item = WeightedTemplateDigests.newWeightedTemplateDigest("x", "y");
        item.setWeight(1713.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
