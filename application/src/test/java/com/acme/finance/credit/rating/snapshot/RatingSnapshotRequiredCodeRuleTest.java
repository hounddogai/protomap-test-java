package com.acme.finance.credit.rating.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RatingSnapshotRequiredCodeRule rule = new RatingSnapshotRequiredCodeRule("rating snapshot needs an entry");
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
