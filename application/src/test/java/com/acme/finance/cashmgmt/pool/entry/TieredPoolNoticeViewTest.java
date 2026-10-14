package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredPoolNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("code-334", "name-332");
        TieredPoolNoticeView view = TieredPoolNoticeViews.toTieredPoolNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredPoolNoticeViews.toTieredPoolNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
