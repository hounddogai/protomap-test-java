package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalConsolidationRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("code-412", "title-672");
        SeasonalConsolidationRollupView view = SeasonalConsolidationRollupViews.toSeasonalConsolidationRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalConsolidationRollupViews.toSeasonalConsolidationRollupViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
