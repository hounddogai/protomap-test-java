package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionSlot item = CashPositionSlots.newCashPositionSlot("code-257", "title-36");
        CashPositionSlotView view = CashPositionSlotViews.toCashPositionSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionSlotViews.toCashPositionSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
