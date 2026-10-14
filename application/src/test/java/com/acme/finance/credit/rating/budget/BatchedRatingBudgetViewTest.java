package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedRatingBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedRatingBudget item = BatchedRatingBudgets.newBatchedRatingBudget("code-165", "label-630");
        BatchedRatingBudgetView view = BatchedRatingBudgetViews.toBatchedRatingBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedRatingBudgetViews.toBatchedRatingBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
