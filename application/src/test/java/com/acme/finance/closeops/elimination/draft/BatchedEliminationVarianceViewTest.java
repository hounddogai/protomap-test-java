package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedEliminationVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedEliminationVariance item = BatchedEliminationVariances.newBatchedEliminationVariance("code-993", "name-271");
        BatchedEliminationVarianceView view = BatchedEliminationVarianceViews.toBatchedEliminationVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedEliminationVarianceViews.toBatchedEliminationVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
