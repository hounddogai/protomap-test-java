package com.acme.finance.fpna.variance.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalVarianceSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalVarianceSlot item = RegionalVarianceSlots.newRegionalVarianceSlot("code-107", "name-751");
        RegionalVarianceSlotView view = RegionalVarianceSlotViews.toRegionalVarianceSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalVarianceSlotViews.toRegionalVarianceSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
