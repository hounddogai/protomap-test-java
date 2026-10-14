package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationWindow item = AllocationWindows.newAllocationWindow("code-613", "name-867");
        AllocationWindowView view = AllocationWindowViews.toAllocationWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationWindowViews.toAllocationWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
