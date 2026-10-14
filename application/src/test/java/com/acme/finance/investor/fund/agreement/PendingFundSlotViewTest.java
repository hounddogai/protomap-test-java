package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingFundSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("code-862", "name-381");
        PendingFundSlotView view = PendingFundSlotViews.toPendingFundSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingFundSlotViews.toPendingFundSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
