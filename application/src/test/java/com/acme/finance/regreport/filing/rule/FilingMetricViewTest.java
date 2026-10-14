package com.acme.finance.regreport.filing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingMetric item = FilingMetrics.newFilingMetric("code-881", "title-156");
        FilingMetricView view = FilingMetricViews.toFilingMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingMetricViews.toFilingMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
