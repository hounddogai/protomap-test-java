package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultStatutoryReturnSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("code-238", "label-526");
        DefaultStatutoryReturnSlotView view = DefaultStatutoryReturnSlotViews.toDefaultStatutoryReturnSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultStatutoryReturnSlotViews.toDefaultStatutoryReturnSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
