package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseRequest item = LeaseRequests.newLeaseRequest("code-91", "name-441");
        LeaseRequestView view = LeaseRequestViews.toLeaseRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseRequestViews.toLeaseRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
