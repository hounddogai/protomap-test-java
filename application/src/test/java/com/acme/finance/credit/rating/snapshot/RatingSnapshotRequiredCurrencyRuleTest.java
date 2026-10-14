package com.acme.finance.credit.rating.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSnapshotRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        RatingSnapshotRequiredCurrencyRule rule = new RatingSnapshotRequiredCurrencyRule("rating snapshot needs a value");
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
