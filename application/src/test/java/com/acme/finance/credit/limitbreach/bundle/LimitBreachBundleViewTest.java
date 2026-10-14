package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("code-393", "label-427");
        LimitBreachBundleView view = LimitBreachBundleViews.toLimitBreachBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachBundleViews.toLimitBreachBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
