package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveFilingScheduleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptiveFilingScheduleLabelLengthRule rule = new AdaptiveFilingScheduleLabelLengthRule(16);
        AdaptiveFilingSchedule item = AdaptiveFilingSchedules.newAdaptiveFilingSchedule("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
