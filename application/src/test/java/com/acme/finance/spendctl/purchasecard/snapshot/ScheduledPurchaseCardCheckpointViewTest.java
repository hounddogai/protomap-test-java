package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledPurchaseCardCheckpoint item = ScheduledPurchaseCardCheckpoints.newScheduledPurchaseCardCheckpoint("code-793", "label-171");
        ScheduledPurchaseCardCheckpointView view = ScheduledPurchaseCardCheckpointViews.toScheduledPurchaseCardCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledPurchaseCardCheckpointViews.toScheduledPurchaseCardCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
