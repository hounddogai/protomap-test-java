package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusMetric item = NexusMetrics.newNexusMetric("code-406", "label-777");
        NexusMetricView view = NexusMetricViews.toNexusMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusMetricViews.toNexusMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
