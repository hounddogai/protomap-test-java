package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackConsolidationRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("code-157", "title-302");
        FallbackConsolidationRollupView view = FallbackConsolidationRollupViews.toFallbackConsolidationRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackConsolidationRollupViews.toFallbackConsolidationRollupViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
