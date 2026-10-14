package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackNexusScheduleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        FallbackNexusScheduleVersionRangeRule rule = new FallbackNexusScheduleVersionRangeRule(255, 86400);
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
