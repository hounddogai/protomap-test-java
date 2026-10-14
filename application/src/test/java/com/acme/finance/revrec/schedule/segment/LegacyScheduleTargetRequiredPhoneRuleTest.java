package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScheduleTargetRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        LegacyScheduleTargetRequiredPhoneRule rule = new LegacyScheduleTargetRequiredPhoneRule("legacy schedule target needs an entry");
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
