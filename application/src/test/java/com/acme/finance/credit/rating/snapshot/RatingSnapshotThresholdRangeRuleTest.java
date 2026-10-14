package com.acme.finance.credit.rating.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingSnapshotThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        RatingSnapshotThresholdRangeRule rule = new RatingSnapshotThresholdRangeRule(4.6, 135.8);
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("x", "y");
        item.setThreshold(137.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
