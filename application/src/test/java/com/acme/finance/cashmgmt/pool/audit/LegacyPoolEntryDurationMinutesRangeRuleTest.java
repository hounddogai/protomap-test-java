package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPoolEntryDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        LegacyPoolEntryDurationMinutesRangeRule rule = new LegacyPoolEntryDurationMinutesRangeRule(120, 86400);
        LegacyPoolEntry item = LegacyPoolEntries.newLegacyPoolEntry("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
