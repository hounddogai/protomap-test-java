package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictBillingSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("code-85", "title-103");
        StrictBillingSlotView view = StrictBillingSlotViews.toStrictBillingSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictBillingSlotViews.toStrictBillingSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
