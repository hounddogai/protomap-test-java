package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("code-156", "title-386");
        PolicyBreachProfileView view = PolicyBreachProfileViews.toPolicyBreachProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachProfileViews.toPolicyBreachProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
