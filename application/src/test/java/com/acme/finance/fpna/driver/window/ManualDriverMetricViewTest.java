package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualDriverMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualDriverMetric item = ManualDriverMetrics.newManualDriverMetric("code-157", "label-605");
        ManualDriverMetricView view = ManualDriverMetricViews.toManualDriverMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualDriverMetricViews.toManualDriverMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
