package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalReconciliationCheckpointBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        SeasonalReconciliationCheckpointBookingDateRangeRule rule = new SeasonalReconciliationCheckpointBookingDateRangeRule(16, 64);
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("x", "y");
        item.setBookingDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
