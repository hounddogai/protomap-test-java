package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualLeaseBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualLeaseBaseline item = ManualLeaseBaselines.newManualLeaseBaseline("code-38", "name-318");
        ManualLeaseBaselineView view = ManualLeaseBaselineViews.toManualLeaseBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualLeaseBaselineViews.toManualLeaseBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
