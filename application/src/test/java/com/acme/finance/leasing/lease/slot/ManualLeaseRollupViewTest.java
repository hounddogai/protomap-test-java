package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualLeaseRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("code-141", "name-801");
        ManualLeaseRollupView view = ManualLeaseRollupViews.toManualLeaseRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualLeaseRollupViews.toManualLeaseRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
