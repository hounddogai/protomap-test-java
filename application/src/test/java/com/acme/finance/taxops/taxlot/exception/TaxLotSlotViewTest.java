package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("code-50", "title-480");
        TaxLotSlotView view = TaxLotSlotViews.toTaxLotSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotSlotViews.toTaxLotSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
