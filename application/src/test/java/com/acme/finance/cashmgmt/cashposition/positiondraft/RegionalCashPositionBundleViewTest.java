package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalCashPositionBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalCashPositionBundle item = RegionalCashPositionBundles.newRegionalCashPositionBundle("code-252", "name-846");
        RegionalCashPositionBundleView view = RegionalCashPositionBundleViews.toRegionalCashPositionBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalCashPositionBundleViews.toRegionalCashPositionBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
