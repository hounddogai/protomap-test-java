package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationVariance item = AllocationVariances.newAllocationVariance("code-454", "name-307");
        AllocationVarianceView view = AllocationVarianceViews.toAllocationVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationVarianceViews.toAllocationVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
