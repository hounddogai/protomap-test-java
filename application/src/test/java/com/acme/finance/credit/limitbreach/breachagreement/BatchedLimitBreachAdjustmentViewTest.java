package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedLimitBreachAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedLimitBreachAdjustment item = BatchedLimitBreachAdjustments.newBatchedLimitBreachAdjustment("code-950", "title-118");
        BatchedLimitBreachAdjustmentView view = BatchedLimitBreachAdjustmentViews.toBatchedLimitBreachAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedLimitBreachAdjustmentViews.toBatchedLimitBreachAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
