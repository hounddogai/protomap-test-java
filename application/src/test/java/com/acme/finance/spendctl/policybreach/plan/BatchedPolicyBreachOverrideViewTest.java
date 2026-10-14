package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPolicyBreachOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPolicyBreachOverride item = BatchedPolicyBreachOverrides.newBatchedPolicyBreachOverride("code-699", "title-903");
        BatchedPolicyBreachOverrideView view = BatchedPolicyBreachOverrideViews.toBatchedPolicyBreachOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPolicyBreachOverrideViews.toBatchedPolicyBreachOverrideViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
