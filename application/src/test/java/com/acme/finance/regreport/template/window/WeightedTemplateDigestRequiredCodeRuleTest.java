package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedTemplateDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedTemplateDigestRequiredCodeRule rule = new WeightedTemplateDigestRequiredCodeRule("weighted template digest needs this field");
        WeightedTemplateDigest item = WeightedTemplateDigests.newWeightedTemplateDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
