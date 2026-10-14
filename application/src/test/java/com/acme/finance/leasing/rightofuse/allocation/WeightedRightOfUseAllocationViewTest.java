package com.acme.finance.leasing.rightofuse.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedRightOfUseAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedRightOfUseAllocation item = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation("code-665", "label-484");
        WeightedRightOfUseAllocationView view = WeightedRightOfUseAllocationViews.toWeightedRightOfUseAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedRightOfUseAllocationViews.toWeightedRightOfUseAllocationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
