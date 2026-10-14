package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredSweepBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredSweepBatch item = TieredSweepBatches.newTieredSweepBatch("code-938", "name-955");
        TieredSweepBatchView view = TieredSweepBatchViews.toTieredSweepBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredSweepBatchViews.toTieredSweepBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
