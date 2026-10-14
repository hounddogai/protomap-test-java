package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseMetric item = RightOfUseMetrics.newRightOfUseMetric("code-448", "label-669");
        RightOfUseMetricView view = RightOfUseMetricViews.toRightOfUseMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseMetricViews.toRightOfUseMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
