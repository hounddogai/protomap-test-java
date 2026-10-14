package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavAllocation item = NavAllocations.newNavAllocation("code-801", "label-98");
        NavAllocationView view = NavAllocationViews.toNavAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavAllocationViews.toNavAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
