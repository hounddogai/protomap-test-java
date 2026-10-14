package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalPurchaseCardCheckpoint item = SeasonalPurchaseCardCheckpoints.newSeasonalPurchaseCardCheckpoint("code-67", "title-261");
        SeasonalPurchaseCardCheckpointView view = SeasonalPurchaseCardCheckpointViews.toSeasonalPurchaseCardCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalPurchaseCardCheckpointViews.toSeasonalPurchaseCardCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
