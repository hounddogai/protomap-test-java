package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyEliminationRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("code-856", "title-184");
        LegacyEliminationRollupView view = LegacyEliminationRollupViews.toLegacyEliminationRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyEliminationRollupViews.toLegacyEliminationRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
