package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("code-636", "name-544");
        WithholdingSlotView view = WithholdingSlotViews.toWithholdingSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingSlotViews.toWithholdingSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
