package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("code-94", "title-177");
        CapitalCallBatchView view = CapitalCallBatchViews.toCapitalCallBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallBatchViews.toCapitalCallBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
