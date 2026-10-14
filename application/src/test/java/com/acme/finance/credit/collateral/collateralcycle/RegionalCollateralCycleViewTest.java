package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalCollateralCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("code-560", "label-661");
        RegionalCollateralCycleView view = RegionalCollateralCycleViews.toRegionalCollateralCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalCollateralCycleViews.toRegionalCollateralCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
