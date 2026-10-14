package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSchedulePlanValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        AdaptiveSchedulePlanValueDateRangeRule rule = new AdaptiveSchedulePlanValueDateRangeRule(1000, 3600);
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("x", "y");
        item.setValueDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
