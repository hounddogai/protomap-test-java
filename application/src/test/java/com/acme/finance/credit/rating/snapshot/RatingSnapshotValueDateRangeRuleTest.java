package com.acme.finance.credit.rating.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingSnapshotValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        RatingSnapshotValueDateRangeRule rule = new RatingSnapshotValueDateRangeRule(32, 86400);
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
