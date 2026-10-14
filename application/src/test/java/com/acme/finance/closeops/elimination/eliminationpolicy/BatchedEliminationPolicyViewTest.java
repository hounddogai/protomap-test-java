package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedEliminationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("code-560", "label-627");
        BatchedEliminationPolicyView view = BatchedEliminationPolicyViews.toBatchedEliminationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedEliminationPolicyViews.toBatchedEliminationPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
