package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantBundle item = CovenantBundles.newCovenantBundle("code-879", "name-498");
        CovenantBundleView view = CovenantBundleViews.toCovenantBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantBundleViews.toCovenantBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
