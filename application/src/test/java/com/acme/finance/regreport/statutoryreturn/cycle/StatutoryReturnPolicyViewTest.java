package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("code-292", "title-745");
        StatutoryReturnPolicyView view = StatutoryReturnPolicyViews.toStatutoryReturnPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnPolicyViews.toStatutoryReturnPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
