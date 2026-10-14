package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictPoolOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("code-249", "title-519");
        StrictPoolOverrideView view = StrictPoolOverrideViews.toStrictPoolOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictPoolOverrideViews.toStrictPoolOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
