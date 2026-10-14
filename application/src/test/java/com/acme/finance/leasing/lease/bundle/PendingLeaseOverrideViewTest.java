package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingLeaseOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingLeaseOverride item = PendingLeaseOverrides.newPendingLeaseOverride("code-831", "title-109");
        PendingLeaseOverrideView view = PendingLeaseOverrideViews.toPendingLeaseOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingLeaseOverrideViews.toPendingLeaseOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
