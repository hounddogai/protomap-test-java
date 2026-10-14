package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateEstimateRequiredCodeRule rule = new TemplateEstimateRequiredCodeRule("template estimate needs an entry");
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
