package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingLeaseMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingLeaseMetric item = RollingLeaseMetrics.newRollingLeaseMetric("code-872", "title-120");
        RollingLeaseMetricView view = RollingLeaseMetricViews.toRollingLeaseMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingLeaseMetricViews.toRollingLeaseMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
