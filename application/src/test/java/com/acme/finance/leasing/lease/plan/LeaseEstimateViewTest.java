package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("code-587", "label-650");
        LeaseEstimateView view = LeaseEstimateViews.toLeaseEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseEstimateViews.toLeaseEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
