package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptivePolicyBreachWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptivePolicyBreachWindow item = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow("code-399", "title-394");
        AdaptivePolicyBreachWindowView view = AdaptivePolicyBreachWindowViews.toAdaptivePolicyBreachWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptivePolicyBreachWindowViews.toAdaptivePolicyBreachWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
