package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryFilingMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("code-787", "title-448");
        PrimaryFilingMetricView view = PrimaryFilingMetricViews.toPrimaryFilingMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryFilingMetricViews.toPrimaryFilingMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
