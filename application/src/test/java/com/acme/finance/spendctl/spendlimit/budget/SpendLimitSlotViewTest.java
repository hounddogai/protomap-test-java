package com.acme.finance.spendctl.spendlimit.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitSlot item = SpendLimitSlots.newSpendLimitSlot("code-336", "label-454");
        SpendLimitSlotView view = SpendLimitSlotViews.toSpendLimitSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitSlotViews.toSpendLimitSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
