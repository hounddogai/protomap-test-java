package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseRollup item = LeaseRollups.newLeaseRollup("code-18", "name-428");
        LeaseRollupView view = LeaseRollupViews.toLeaseRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseRollupViews.toLeaseRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
