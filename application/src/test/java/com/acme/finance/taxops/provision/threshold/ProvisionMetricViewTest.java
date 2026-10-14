package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("code-30", "label-771");
        ProvisionMetricView view = ProvisionMetricViews.toProvisionMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionMetricViews.toProvisionMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
