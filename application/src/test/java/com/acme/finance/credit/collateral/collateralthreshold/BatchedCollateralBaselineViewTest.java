package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedCollateralBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("code-522", "title-480");
        BatchedCollateralBaselineView view = BatchedCollateralBaselineViews.toBatchedCollateralBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedCollateralBaselineViews.toBatchedCollateralBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
