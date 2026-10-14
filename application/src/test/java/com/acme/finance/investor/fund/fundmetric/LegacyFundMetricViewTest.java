package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyFundMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("code-188", "title-660");
        LegacyFundMetricView view = LegacyFundMetricViews.toLegacyFundMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyFundMetricViews.toLegacyFundMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
