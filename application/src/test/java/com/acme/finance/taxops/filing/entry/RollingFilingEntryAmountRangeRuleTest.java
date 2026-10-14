package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingEntryAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        RollingFilingEntryAmountRangeRule rule = new RollingFilingEntryAmountRangeRule(7.9, 951.0);
        RollingFilingEntry item = RollingFilingEntries.newRollingFilingEntry("x", "y");
        item.setAmount(952.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
