package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedFilingBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("code-727", "name-542");
        BatchedFilingBaselineView view = BatchedFilingBaselineViews.toBatchedFilingBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedFilingBaselineViews.toBatchedFilingBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
