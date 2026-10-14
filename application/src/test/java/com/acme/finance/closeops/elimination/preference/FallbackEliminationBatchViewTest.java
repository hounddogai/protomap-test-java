package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackEliminationBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("code-707", "title-206");
        FallbackEliminationBatchView view = FallbackEliminationBatchViews.toFallbackEliminationBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackEliminationBatchViews.toFallbackEliminationBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
