package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTemplateEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultTemplateEstimateCodeLengthRule rule = new DefaultTemplateEstimateCodeLengthRule(80);
        DefaultTemplateEstimate item = DefaultTemplateEstimates.newDefaultTemplateEstimate("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
