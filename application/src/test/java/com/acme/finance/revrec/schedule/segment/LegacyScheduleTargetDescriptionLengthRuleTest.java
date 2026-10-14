package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScheduleTargetDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        LegacyScheduleTargetDescriptionLengthRule rule = new LegacyScheduleTargetDescriptionLengthRule(86400);
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("x", "y");
        item.setDescription("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
