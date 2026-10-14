package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedPurchaseCardAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedPurchaseCardAllocation item = WeightedPurchaseCardAllocations.newWeightedPurchaseCardAllocation("code-166", "label-620");
        WeightedPurchaseCardAllocationView view = WeightedPurchaseCardAllocationViews.toWeightedPurchaseCardAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedPurchaseCardAllocationViews.toWeightedPurchaseCardAllocationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
