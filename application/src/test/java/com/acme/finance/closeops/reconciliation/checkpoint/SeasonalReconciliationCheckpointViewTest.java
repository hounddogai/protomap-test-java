package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalReconciliationCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("code-699", "name-696");
        SeasonalReconciliationCheckpointView view = SeasonalReconciliationCheckpointViews.toSeasonalReconciliationCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalReconciliationCheckpointViews.toSeasonalReconciliationCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
