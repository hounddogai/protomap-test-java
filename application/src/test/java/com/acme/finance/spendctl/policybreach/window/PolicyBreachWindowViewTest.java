package com.acme.finance.spendctl.policybreach.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("code-862", "title-230");
        PolicyBreachWindowView view = PolicyBreachWindowViews.toPolicyBreachWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachWindowViews.toPolicyBreachWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
