package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedPlanVersionItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedPlanVersionItem item = CappedPlanVersionItems.newCappedPlanVersionItem("code-649", "label-5");
        CappedPlanVersionItemView view = CappedPlanVersionItemViews.toCappedPlanVersionItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedPlanVersionItemViews.toCappedPlanVersionItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
