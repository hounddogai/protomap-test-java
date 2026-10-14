package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverBundle item = DriverBundles.newDriverBundle("code-752", "label-403");
        DriverBundleView view = DriverBundleViews.toDriverBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverBundleViews.toDriverBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
