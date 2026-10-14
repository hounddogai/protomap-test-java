package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateEstimateCodeLengthRule rule = new TemplateEstimateCodeLengthRule(16);
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
