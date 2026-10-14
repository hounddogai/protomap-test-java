package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalCollateralTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("code-2", "name-753");
        RegionalCollateralTargetView view = RegionalCollateralTargetViews.toRegionalCollateralTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalCollateralTargetViews.toRegionalCollateralTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
