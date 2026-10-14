package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanSlot item = HeadcountPlanSlots.newHeadcountPlanSlot("code-351", "title-359");
        HeadcountPlanSlotView view = HeadcountPlanSlotViews.toHeadcountPlanSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanSlotViews.toHeadcountPlanSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
