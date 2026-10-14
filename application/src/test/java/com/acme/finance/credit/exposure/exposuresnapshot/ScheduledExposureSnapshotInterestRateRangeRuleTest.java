package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledExposureSnapshotInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ScheduledExposureSnapshotInterestRateRangeRule rule = new ScheduledExposureSnapshotInterestRateRangeRule(8.6, 1747.0);
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("x", "y");
        item.setInterestRate(1748.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
