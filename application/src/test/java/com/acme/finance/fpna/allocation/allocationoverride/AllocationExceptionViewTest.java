package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationException item = AllocationExceptions.newAllocationException("code-947", "name-217");
        AllocationExceptionView view = AllocationExceptionViews.toAllocationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationExceptionViews.toAllocationExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
