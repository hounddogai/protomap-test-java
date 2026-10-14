package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardCheckpointRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        SeasonalPurchaseCardCheckpointRequiredContactEmailRule rule = new SeasonalPurchaseCardCheckpointRequiredContactEmailRule(
                "seasonal purchase card checkpoint needs a value");
        SeasonalPurchaseCardCheckpoint item = SeasonalPurchaseCardCheckpoints.newSeasonalPurchaseCardCheckpoint("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
