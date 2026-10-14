package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureMetric item = ExposureMetrics.newExposureMetric("code-346", "title-479");
        ExposureMetricView view = ExposureMetricViews.toExposureMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureMetricViews.toExposureMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
