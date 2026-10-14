package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictPolicyBreachWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("code-377", "name-519");
        StrictPolicyBreachWindowView view = StrictPolicyBreachWindowViews.toStrictPolicyBreachWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictPolicyBreachWindowViews.toStrictPolicyBreachWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
