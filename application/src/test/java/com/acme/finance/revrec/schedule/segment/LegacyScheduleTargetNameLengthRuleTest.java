package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScheduleTargetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyScheduleTargetNameLengthRule rule = new LegacyScheduleTargetNameLengthRule(120);
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
