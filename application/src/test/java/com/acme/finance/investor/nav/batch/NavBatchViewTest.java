package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavBatch item = NavBatches.newNavBatch("code-124", "label-459");
        NavBatchView view = NavBatchViews.toNavBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavBatchViews.toNavBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
