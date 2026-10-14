package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("code-674", "title-912");
        SpendLimitMetricView view = SpendLimitMetricViews.toSpendLimitMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitMetricViews.toSpendLimitMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
