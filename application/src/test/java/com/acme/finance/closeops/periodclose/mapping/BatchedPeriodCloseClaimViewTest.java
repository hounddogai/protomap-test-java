package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPeriodCloseClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("code-83", "title-333");
        BatchedPeriodCloseClaimView view = BatchedPeriodCloseClaimViews.toBatchedPeriodCloseClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPeriodCloseClaimViews.toBatchedPeriodCloseClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
