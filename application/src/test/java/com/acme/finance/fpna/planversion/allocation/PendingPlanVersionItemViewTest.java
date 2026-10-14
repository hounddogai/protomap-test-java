package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingPlanVersionItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("code-326", "title-697");
        PendingPlanVersionItemView view = PendingPlanVersionItemViews.toPendingPlanVersionItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingPlanVersionItemViews.toPendingPlanVersionItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
