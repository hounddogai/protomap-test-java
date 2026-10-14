package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("code-492", "title-890");
        PurchaseCardCheckpointView view = PurchaseCardCheckpointViews.toPurchaseCardCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardCheckpointViews.toPurchaseCardCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
