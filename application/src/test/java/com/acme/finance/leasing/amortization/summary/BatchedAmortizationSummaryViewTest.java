package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedAmortizationSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedAmortizationSummary item = BatchedAmortizationSummaries.newBatchedAmortizationSummary("code-410", "label-637");
        BatchedAmortizationSummaryView view = BatchedAmortizationSummaryViews.toBatchedAmortizationSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedAmortizationSummaryViews.toBatchedAmortizationSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
