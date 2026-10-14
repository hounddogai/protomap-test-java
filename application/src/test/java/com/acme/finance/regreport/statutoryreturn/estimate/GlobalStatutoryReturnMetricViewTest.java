package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalStatutoryReturnMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalStatutoryReturnMetric item = GlobalStatutoryReturnMetrics.newGlobalStatutoryReturnMetric("code-332", "label-771");
        GlobalStatutoryReturnMetricView view = GlobalStatutoryReturnMetricViews.toGlobalStatutoryReturnMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalStatutoryReturnMetricViews.toGlobalStatutoryReturnMetricViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
