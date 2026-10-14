package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveScheduleVarianceRequiredCodeRule rule = new AdaptiveScheduleVarianceRequiredCodeRule("adaptive schedule variance needs a value");
        AdaptiveScheduleVariance item = AdaptiveScheduleVariances.newAdaptiveScheduleVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
