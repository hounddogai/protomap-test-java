package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingMetric item = FilingMetrics.newFilingMetric("code-472", "name-536");
        FilingMetricView view = FilingMetricViews.toFilingMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingMetricViews.toFilingMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
