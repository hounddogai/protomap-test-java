package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseMetric item = LeaseMetrics.newLeaseMetric("code-517", "title-382");
        LeaseMetricView view = LeaseMetricViews.toLeaseMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseMetricViews.toLeaseMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
