package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledConsolidationAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("code-673", "name-528");
        ScheduledConsolidationAllocationView view = ScheduledConsolidationAllocationViews.toScheduledConsolidationAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledConsolidationAllocationViews.toScheduledConsolidationAllocationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
