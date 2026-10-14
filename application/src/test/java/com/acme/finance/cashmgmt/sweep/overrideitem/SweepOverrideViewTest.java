package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepOverride item = SweepOverrides.newSweepOverride("code-209", "title-67");
        SweepOverrideView view = SweepOverrideViews.toSweepOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepOverrideViews.toSweepOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
