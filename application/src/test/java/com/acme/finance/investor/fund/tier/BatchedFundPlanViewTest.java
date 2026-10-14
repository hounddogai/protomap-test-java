package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedFundPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("code-766", "label-936");
        BatchedFundPlanView view = BatchedFundPlanViews.toBatchedFundPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedFundPlanViews.toBatchedFundPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
