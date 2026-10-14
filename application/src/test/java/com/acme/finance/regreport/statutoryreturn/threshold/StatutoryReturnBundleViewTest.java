package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnBundle item = StatutoryReturnBundles.newStatutoryReturnBundle("code-745", "title-869");
        StatutoryReturnBundleView view = StatutoryReturnBundleViews.toStatutoryReturnBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnBundleViews.toStatutoryReturnBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
