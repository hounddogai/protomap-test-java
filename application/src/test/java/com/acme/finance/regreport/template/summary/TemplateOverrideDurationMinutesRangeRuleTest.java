package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateOverrideDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        TemplateOverrideDurationMinutesRangeRule rule = new TemplateOverrideDurationMinutesRangeRule(120, 1000);
        TemplateOverride item = TemplateOverrides.newTemplateOverride("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
