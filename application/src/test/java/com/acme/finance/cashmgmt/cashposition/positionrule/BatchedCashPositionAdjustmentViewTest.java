package com.acme.finance.cashmgmt.cashposition.positionrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedCashPositionAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedCashPositionAdjustment item = BatchedCashPositionAdjustments.newBatchedCashPositionAdjustment("code-155", "label-555");
        BatchedCashPositionAdjustmentView view = BatchedCashPositionAdjustmentViews.toBatchedCashPositionAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedCashPositionAdjustmentViews.toBatchedCashPositionAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
