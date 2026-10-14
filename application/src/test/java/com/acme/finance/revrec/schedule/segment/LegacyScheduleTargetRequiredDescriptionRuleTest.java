package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScheduleTargetRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        LegacyScheduleTargetRequiredDescriptionRule rule = new LegacyScheduleTargetRequiredDescriptionRule("legacy schedule target needs this field");
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
