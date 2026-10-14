package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateEstimateRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        TemplateEstimateRequiredTimezoneRule rule = new TemplateEstimateRequiredTimezoneRule("template estimate needs this field");
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
