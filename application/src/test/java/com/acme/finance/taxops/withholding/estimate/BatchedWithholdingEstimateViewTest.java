package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedWithholdingEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("code-187", "label-277");
        BatchedWithholdingEstimateView view = BatchedWithholdingEstimateViews.toBatchedWithholdingEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedWithholdingEstimateViews.toBatchedWithholdingEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
