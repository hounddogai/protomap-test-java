package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardCheckpointContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        SeasonalPurchaseCardCheckpointContactEmailLengthRule rule = new SeasonalPurchaseCardCheckpointContactEmailLengthRule(255);
        SeasonalPurchaseCardCheckpoint item = SeasonalPurchaseCardCheckpoints.newSeasonalPurchaseCardCheckpoint("x", "y");
        item.setContactEmail("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
