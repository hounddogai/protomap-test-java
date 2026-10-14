package com.acme.finance.cashmgmt.cashposition.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionMetric item = CashPositionMetrics.newCashPositionMetric("code-12", "name-926");
        CashPositionMetricView view = CashPositionMetricViews.toCashPositionMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionMetricViews.toCashPositionMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
