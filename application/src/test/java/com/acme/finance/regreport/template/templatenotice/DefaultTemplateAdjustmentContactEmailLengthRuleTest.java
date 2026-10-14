package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTemplateAdjustmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        DefaultTemplateAdjustmentContactEmailLengthRule rule = new DefaultTemplateAdjustmentContactEmailLengthRule(120);
        DefaultTemplateAdjustment item = DefaultTemplateAdjustments.newDefaultTemplateAdjustment("x", "y");
        item.setContactEmail("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
