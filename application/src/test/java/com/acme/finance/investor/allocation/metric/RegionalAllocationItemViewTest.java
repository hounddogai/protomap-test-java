package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalAllocationItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("code-80", "name-537");
        RegionalAllocationItemView view = RegionalAllocationItemViews.toRegionalAllocationItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalAllocationItemViews.toRegionalAllocationItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
