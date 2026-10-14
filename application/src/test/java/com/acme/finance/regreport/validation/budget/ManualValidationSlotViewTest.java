package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualValidationSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualValidationSlot item = ManualValidationSlots.newManualValidationSlot("code-441", "title-872");
        ManualValidationSlotView view = ManualValidationSlotViews.toManualValidationSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualValidationSlotViews.toManualValidationSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
