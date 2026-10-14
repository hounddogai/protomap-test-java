package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledPeriodCloseAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("code-199", "label-719");
        ScheduledPeriodCloseAllocationView view = ScheduledPeriodCloseAllocationViews.toScheduledPeriodCloseAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledPeriodCloseAllocationViews.toScheduledPeriodCloseAllocationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
