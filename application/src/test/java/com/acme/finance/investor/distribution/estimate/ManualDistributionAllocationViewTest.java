package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualDistributionAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualDistributionAllocation item = ManualDistributionAllocations.newManualDistributionAllocation("code-292", "name-75");
        ManualDistributionAllocationView view = ManualDistributionAllocationViews.toManualDistributionAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualDistributionAllocationViews.toManualDistributionAllocationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
