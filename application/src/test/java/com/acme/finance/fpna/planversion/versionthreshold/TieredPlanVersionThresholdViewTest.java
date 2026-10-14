package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredPlanVersionThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("code-783", "title-113");
        TieredPlanVersionThresholdView view = TieredPlanVersionThresholdViews.toTieredPlanVersionThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredPlanVersionThresholdViews.toTieredPlanVersionThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
