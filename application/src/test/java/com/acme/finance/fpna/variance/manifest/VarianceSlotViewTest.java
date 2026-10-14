package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceSlot item = VarianceSlots.newVarianceSlot("code-128", "name-523");
        VarianceSlotView view = VarianceSlotViews.toVarianceSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceSlotViews.toVarianceSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
