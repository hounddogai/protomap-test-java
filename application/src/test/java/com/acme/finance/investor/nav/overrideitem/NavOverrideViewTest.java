package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavOverride item = NavOverrides.newNavOverride("code-499", "label-755");
        NavOverrideView view = NavOverrideViews.toNavOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavOverrideViews.toNavOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
