package com.acme.finance.regreport.validation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveValidationScheduleRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        AdaptiveValidationScheduleRequiredSummaryRule rule = new AdaptiveValidationScheduleRequiredSummaryRule("adaptive validation schedule needs an entry");
        AdaptiveValidationSchedule item = AdaptiveValidationSchedules.newAdaptiveValidationSchedule("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
