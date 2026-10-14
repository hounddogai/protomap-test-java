package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationMapping item = AllocationMappings.newAllocationMapping("code-628", "label-124");
        AllocationMappingView view = AllocationMappingViews.toAllocationMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationMappingViews.toAllocationMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
