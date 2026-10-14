package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseDraft item = RightOfUseDrafts.newRightOfUseDraft("code-31", "name-152");
        RightOfUseDraftView view = RightOfUseDraftViews.toRightOfUseDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseDraftViews.toRightOfUseDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
