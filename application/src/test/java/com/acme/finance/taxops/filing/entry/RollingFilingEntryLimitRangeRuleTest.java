package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingEntryLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        RollingFilingEntryLimitRangeRule rule = new RollingFilingEntryLimitRangeRule(32, 64);
        RollingFilingEntry item = RollingFilingEntries.newRollingFilingEntry("x", "y");
        item.setLimit(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
