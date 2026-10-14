package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationCheckpoint item = ReconciliationCheckpoints.newReconciliationCheckpoint("code-262", "name-452");
        ReconciliationCheckpointView view = ReconciliationCheckpointViews.toReconciliationCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationCheckpointViews.toReconciliationCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
