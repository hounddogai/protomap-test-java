package com.acme.finance.leasing.remeasurement.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementSlot item = RemeasurementSlots.newRemeasurementSlot("code-191", "name-617");
        RemeasurementSlotView view = RemeasurementSlotViews.toRemeasurementSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementSlotViews.toRemeasurementSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
