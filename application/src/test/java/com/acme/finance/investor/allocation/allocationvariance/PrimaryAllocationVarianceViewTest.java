package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryAllocationVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("code-915", "name-588");
        PrimaryAllocationVarianceView view = PrimaryAllocationVarianceViews.toPrimaryAllocationVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryAllocationVarianceViews.toPrimaryAllocationVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
