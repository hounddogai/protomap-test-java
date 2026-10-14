package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("code-459", "title-413");
        ReconciliationSlotView view = ReconciliationSlotViews.toReconciliationSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationSlotViews.toReconciliationSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
