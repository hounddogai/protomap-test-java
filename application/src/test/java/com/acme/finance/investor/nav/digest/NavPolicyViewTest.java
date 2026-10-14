package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavPolicy item = NavPolicies.newNavPolicy("code-572", "name-321");
        NavPolicyView view = NavPolicyViews.toNavPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavPolicyViews.toNavPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
