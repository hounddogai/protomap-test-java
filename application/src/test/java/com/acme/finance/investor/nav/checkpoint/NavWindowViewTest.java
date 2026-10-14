package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavWindow item = NavWindows.newNavWindow("code-363", "label-308");
        NavWindowView view = NavWindowViews.toNavWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavWindowViews.toNavWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
