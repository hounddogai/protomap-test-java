package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("code-973", "title-60");
        LeaseThresholdView view = LeaseThresholdViews.toLeaseThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseThresholdViews.toLeaseThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
