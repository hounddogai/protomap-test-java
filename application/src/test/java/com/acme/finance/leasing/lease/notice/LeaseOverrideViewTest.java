package com.acme.finance.leasing.lease.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseOverride item = LeaseOverrides.newLeaseOverride("code-226", "label-461");
        LeaseOverrideView view = LeaseOverrideViews.toLeaseOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseOverrideViews.toLeaseOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
