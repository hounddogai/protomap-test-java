package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionBundle item = PlanVersionBundles.newPlanVersionBundle("code-504", "label-274");
        PlanVersionBundleView view = PlanVersionBundleViews.toPlanVersionBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionBundleViews.toPlanVersionBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
