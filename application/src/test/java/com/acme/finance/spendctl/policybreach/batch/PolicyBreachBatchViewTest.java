package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("code-592", "name-218");
        PolicyBreachBatchView view = PolicyBreachBatchViews.toPolicyBreachBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachBatchViews.toPolicyBreachBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
