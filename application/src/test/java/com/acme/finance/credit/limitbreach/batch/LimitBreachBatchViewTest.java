package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachBatch item = LimitBreachBatches.newLimitBreachBatch("code-272", "name-186");
        LimitBreachBatchView view = LimitBreachBatchViews.toLimitBreachBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachBatchViews.toLimitBreachBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
