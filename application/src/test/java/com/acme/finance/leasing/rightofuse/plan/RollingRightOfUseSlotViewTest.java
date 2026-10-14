package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingRightOfUseSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingRightOfUseSlot item = RollingRightOfUseSlots.newRollingRightOfUseSlot("code-221", "label-599");
        RollingRightOfUseSlotView view = RollingRightOfUseSlotViews.toRollingRightOfUseSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingRightOfUseSlotViews.toRollingRightOfUseSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
