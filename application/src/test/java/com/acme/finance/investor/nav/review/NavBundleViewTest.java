package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavBundle item = NavBundles.newNavBundle("code-201", "name-857");
        NavBundleView view = NavBundleViews.toNavBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavBundleViews.toNavBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
