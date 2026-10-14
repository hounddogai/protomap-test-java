package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalLimitBreachSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalLimitBreachSnapshot item = RegionalLimitBreachSnapshots.newRegionalLimitBreachSnapshot("code-413", "label-468");
        RegionalLimitBreachSnapshotView view = RegionalLimitBreachSnapshotViews.toRegionalLimitBreachSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalLimitBreachSnapshotViews.toRegionalLimitBreachSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
