package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CollateralEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CollateralEstimate item = CollateralEstimates.newCollateralEstimate("code-543", "name-882");
        CollateralEstimateView view = CollateralEstimateViews.toCollateralEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CollateralEstimateViews.toCollateralEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
