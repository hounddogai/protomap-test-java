package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplatePlanRequiredCodeRule rule = new TemplatePlanRequiredCodeRule("template plan needs an entry");
        TemplatePlan item = TemplatePlans.newTemplatePlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
