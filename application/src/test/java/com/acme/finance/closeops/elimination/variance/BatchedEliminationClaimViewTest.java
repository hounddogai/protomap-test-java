package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedEliminationClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("code-347", "label-137");
        BatchedEliminationClaimView view = BatchedEliminationClaimViews.toBatchedEliminationClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedEliminationClaimViews.toBatchedEliminationClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
