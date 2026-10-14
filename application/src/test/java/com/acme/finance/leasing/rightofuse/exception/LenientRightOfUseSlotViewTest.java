package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientRightOfUseSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("code-558", "title-917");
        LenientRightOfUseSlotView view = LenientRightOfUseSlotViews.toLenientRightOfUseSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientRightOfUseSlotViews.toLenientRightOfUseSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
