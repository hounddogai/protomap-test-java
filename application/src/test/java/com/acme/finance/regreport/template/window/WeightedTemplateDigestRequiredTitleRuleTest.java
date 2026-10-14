package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedTemplateDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedTemplateDigestRequiredTitleRule rule = new WeightedTemplateDigestRequiredTitleRule("weighted template digest needs an entry");
        WeightedTemplateDigest item = WeightedTemplateDigests.newWeightedTemplateDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
