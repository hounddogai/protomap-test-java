package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedAllocationItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedAllocationItem item = WeightedAllocationItems.newWeightedAllocationItem("code-941", "label-837");
        WeightedAllocationItemView view = WeightedAllocationItemViews.toWeightedAllocationItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedAllocationItemViews.toWeightedAllocationItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
