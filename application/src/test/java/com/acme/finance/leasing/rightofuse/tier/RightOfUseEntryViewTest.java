package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("code-850", "title-452");
        RightOfUseEntryView view = RightOfUseEntryViews.toRightOfUseEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseEntryViews.toRightOfUseEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
