package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTemplateAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultTemplateAdjustmentRequiredCodeRule rule = new DefaultTemplateAdjustmentRequiredCodeRule("default template adjustment needs an entry");
        DefaultTemplateAdjustment item = DefaultTemplateAdjustments.newDefaultTemplateAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
