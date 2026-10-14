package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplatePolicyLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        TemplatePolicyLimitRangeRule rule = new TemplatePolicyLimitRangeRule(64, 86400);
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
