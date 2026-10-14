package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPeriodCloseBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPeriodCloseBundle item = BatchedPeriodCloseBundles.newBatchedPeriodCloseBundle("code-292", "label-206");
        BatchedPeriodCloseBundleView view = BatchedPeriodCloseBundleViews.toBatchedPeriodCloseBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPeriodCloseBundleViews.toBatchedPeriodCloseBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
