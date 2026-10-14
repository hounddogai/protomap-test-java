package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveFilingScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveFilingScheduleRequiredCodeRule rule = new AdaptiveFilingScheduleRequiredCodeRule("adaptive filing schedule needs a value");
        AdaptiveFilingSchedule item = AdaptiveFilingSchedules.newAdaptiveFilingSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
