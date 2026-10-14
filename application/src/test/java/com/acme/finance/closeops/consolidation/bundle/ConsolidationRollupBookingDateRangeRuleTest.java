package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationRollupBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ConsolidationRollupBookingDateRangeRule rule = new ConsolidationRollupBookingDateRangeRule(120, 1000);
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("x", "y");
        item.setBookingDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
