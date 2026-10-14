package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedTaxReturnBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedTaxReturnBatch item = CappedTaxReturnBatches.newCappedTaxReturnBatch("code-547", "label-658");
        CappedTaxReturnBatchView view = CappedTaxReturnBatchViews.toCappedTaxReturnBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedTaxReturnBatchViews.toCappedTaxReturnBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
