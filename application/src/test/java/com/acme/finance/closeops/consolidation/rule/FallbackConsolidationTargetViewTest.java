package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackConsolidationTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("code-497", "title-928");
        FallbackConsolidationTargetView view = FallbackConsolidationTargetViews.toFallbackConsolidationTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackConsolidationTargetViews.toFallbackConsolidationTargetViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
