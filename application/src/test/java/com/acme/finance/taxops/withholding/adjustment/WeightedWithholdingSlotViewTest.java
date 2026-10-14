package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedWithholdingSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedWithholdingSlot item = WeightedWithholdingSlots.newWeightedWithholdingSlot("code-860", "title-415");
        WeightedWithholdingSlotView view = WeightedWithholdingSlotViews.toWeightedWithholdingSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedWithholdingSlotViews.toWeightedWithholdingSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
