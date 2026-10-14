package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepTier item = SweepTiers.newSweepTier("code-658", "label-445");
        SweepTierView view = SweepTierViews.toSweepTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepTierViews.toSweepTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
