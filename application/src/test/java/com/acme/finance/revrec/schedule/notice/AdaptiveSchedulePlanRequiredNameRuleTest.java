package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveSchedulePlanRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AdaptiveSchedulePlanRequiredNameRule rule = new AdaptiveSchedulePlanRequiredNameRule("adaptive schedule plan needs an entry");
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
