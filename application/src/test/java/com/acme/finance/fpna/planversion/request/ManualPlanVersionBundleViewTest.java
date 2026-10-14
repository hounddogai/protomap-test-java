package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualPlanVersionBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("code-216", "label-520");
        ManualPlanVersionBundleView view = ManualPlanVersionBundleViews.toManualPlanVersionBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualPlanVersionBundleViews.toManualPlanVersionBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
