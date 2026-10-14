package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateEstimateTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        TemplateEstimateTimezoneLengthRule rule = new TemplateEstimateTimezoneLengthRule(64);
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("x", "y");
        item.setTimezone("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
