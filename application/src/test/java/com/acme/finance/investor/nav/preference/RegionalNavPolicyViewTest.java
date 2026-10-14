package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalNavPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("code-123", "name-758");
        RegionalNavPolicyView view = RegionalNavPolicyViews.toRegionalNavPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalNavPolicyViews.toRegionalNavPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
