package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedConsolidationTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("code-363", "title-277");
        BatchedConsolidationTargetView view = BatchedConsolidationTargetViews.toBatchedConsolidationTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedConsolidationTargetViews.toBatchedConsolidationTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
