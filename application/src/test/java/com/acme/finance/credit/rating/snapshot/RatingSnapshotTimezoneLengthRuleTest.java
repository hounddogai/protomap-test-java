package com.acme.finance.credit.rating.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSnapshotTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        RatingSnapshotTimezoneLengthRule rule = new RatingSnapshotTimezoneLengthRule(80);
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("x", "y");
        item.setTimezone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
