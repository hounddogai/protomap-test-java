package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalCreditLineSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("code-854", "label-748");
        RegionalCreditLineSlotView view = RegionalCreditLineSlotViews.toRegionalCreditLineSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalCreditLineSlotViews.toRegionalCreditLineSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
