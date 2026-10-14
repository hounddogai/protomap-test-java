package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingBatch item = FilingBatches.newFilingBatch("code-866", "label-346");
        FilingBatchView view = FilingBatchViews.toFilingBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingBatchViews.toFilingBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
