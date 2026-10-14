package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateTierRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplateTierRequiredTitleRule rule = new TemplateTierRequiredTitleRule("template tier needs a value");
        TemplateTier item = TemplateTiers.newTemplateTier("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
