package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureAllocation item = ExposureAllocations.newExposureAllocation("code-749", "title-298");
        ExposureAllocationView view = ExposureAllocationViews.toExposureAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureAllocationViews.toExposureAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
