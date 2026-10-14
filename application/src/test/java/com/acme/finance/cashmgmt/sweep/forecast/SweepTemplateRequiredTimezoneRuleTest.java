package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepTemplateRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        SweepTemplateRequiredTimezoneRule rule = new SweepTemplateRequiredTimezoneRule("sweep template needs a value");
        SweepTemplate item = SweepTemplates.newSweepTemplate("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
