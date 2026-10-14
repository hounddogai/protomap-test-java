package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredExposureAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("code-267", "name-453");
        TieredExposureAllocationView view = TieredExposureAllocationViews.toTieredExposureAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredExposureAllocationViews.toTieredExposureAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
