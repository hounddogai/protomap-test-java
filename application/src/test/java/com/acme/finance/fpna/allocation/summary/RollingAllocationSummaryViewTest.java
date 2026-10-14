package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingAllocationSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("code-548", "label-310");
        RollingAllocationSummaryView view = RollingAllocationSummaryViews.toRollingAllocationSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingAllocationSummaryViews.toRollingAllocationSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
