package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryCollateralMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryCollateralMetric item = PrimaryCollateralMetrics.newPrimaryCollateralMetric("code-937", "label-737");
        PrimaryCollateralMetricView view = PrimaryCollateralMetricViews.toPrimaryCollateralMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryCollateralMetricViews.toPrimaryCollateralMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
