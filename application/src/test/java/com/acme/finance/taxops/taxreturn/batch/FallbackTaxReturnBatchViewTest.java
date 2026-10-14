package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackTaxReturnBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackTaxReturnBatch item = FallbackTaxReturnBatches.newFallbackTaxReturnBatch("code-404", "title-600");
        FallbackTaxReturnBatchView view = FallbackTaxReturnBatchViews.toFallbackTaxReturnBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackTaxReturnBatchViews.toFallbackTaxReturnBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
