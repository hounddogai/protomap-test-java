package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalCollateralCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("code-98", "label-392");
        SeasonalCollateralCycleView view = SeasonalCollateralCycleViews.toSeasonalCollateralCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalCollateralCycleViews.toSeasonalCollateralCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
