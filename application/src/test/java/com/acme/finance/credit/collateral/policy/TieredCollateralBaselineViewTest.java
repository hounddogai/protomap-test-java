package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredCollateralBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredCollateralBaseline item = TieredCollateralBaselines.newTieredCollateralBaseline("code-428", "label-724");
        TieredCollateralBaselineView view = TieredCollateralBaselineViews.toTieredCollateralBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredCollateralBaselineViews.toTieredCollateralBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
