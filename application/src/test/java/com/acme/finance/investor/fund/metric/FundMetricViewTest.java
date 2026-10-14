package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundMetric item = FundMetrics.newFundMetric("code-426", "name-936");
        FundMetricView view = FundMetricViews.toFundMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundMetricViews.toFundMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
