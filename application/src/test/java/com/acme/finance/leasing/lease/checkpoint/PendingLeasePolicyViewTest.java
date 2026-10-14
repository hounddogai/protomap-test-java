package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingLeasePolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingLeasePolicy item = PendingLeasePolicies.newPendingLeasePolicy("code-779", "name-310");
        PendingLeasePolicyView view = PendingLeasePolicyViews.toPendingLeasePolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingLeasePolicyViews.toPendingLeasePolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
