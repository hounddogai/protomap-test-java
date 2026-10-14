package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardCheckpointRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalPurchaseCardCheckpointRequiredTitleRule rule = new SeasonalPurchaseCardCheckpointRequiredTitleRule("seasonal purchase card checkpoint needs an entry");
        SeasonalPurchaseCardCheckpoint item = SeasonalPurchaseCardCheckpoints.newSeasonalPurchaseCardCheckpoint("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
