package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackCollateralThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("code-355", "label-936");
        FallbackCollateralThresholdView view = FallbackCollateralThresholdViews.toFallbackCollateralThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackCollateralThresholdViews.toFallbackCollateralThresholdViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
