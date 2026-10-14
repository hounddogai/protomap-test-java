package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateEstimateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TemplateEstimateLabelLengthRule rule = new TemplateEstimateLabelLengthRule(3600);
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
