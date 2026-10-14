package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CollateralScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CollateralScore item = CollateralScores.newCollateralScore("code-508", "name-792");
        CollateralScoreView view = CollateralScoreViews.toCollateralScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CollateralScoreViews.toCollateralScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
