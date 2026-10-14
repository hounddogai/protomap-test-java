package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("code-345", "name-478");
        RightOfUseSlotView view = RightOfUseSlotViews.toRightOfUseSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseSlotViews.toRightOfUseSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
