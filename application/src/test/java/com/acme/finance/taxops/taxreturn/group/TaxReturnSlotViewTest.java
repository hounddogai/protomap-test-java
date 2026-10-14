package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnSlot item = TaxReturnSlots.newTaxReturnSlot("code-953", "title-64");
        TaxReturnSlotView view = TaxReturnSlotViews.toTaxReturnSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnSlotViews.toTaxReturnSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
