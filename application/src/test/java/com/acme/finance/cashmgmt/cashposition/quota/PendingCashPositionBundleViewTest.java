package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingCashPositionBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("code-661", "title-786");
        PendingCashPositionBundleView view = PendingCashPositionBundleViews.toPendingCashPositionBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingCashPositionBundleViews.toPendingCashPositionBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
