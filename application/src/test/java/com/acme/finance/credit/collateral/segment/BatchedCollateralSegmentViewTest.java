package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedCollateralSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("code-802", "name-824");
        BatchedCollateralSegmentView view = BatchedCollateralSegmentViews.toBatchedCollateralSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedCollateralSegmentViews.toBatchedCollateralSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
