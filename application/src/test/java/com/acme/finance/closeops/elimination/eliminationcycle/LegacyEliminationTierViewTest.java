package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyEliminationTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("code-142", "name-125");
        LegacyEliminationTierView view = LegacyEliminationTierViews.toLegacyEliminationTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyEliminationTierViews.toLegacyEliminationTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
