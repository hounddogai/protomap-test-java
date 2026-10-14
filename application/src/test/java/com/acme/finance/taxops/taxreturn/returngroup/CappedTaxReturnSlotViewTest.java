package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedTaxReturnSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("code-501", "name-194");
        CappedTaxReturnSlotView view = CappedTaxReturnSlotViews.toCappedTaxReturnSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedTaxReturnSlotViews.toCappedTaxReturnSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
