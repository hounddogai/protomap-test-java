package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalTaxReturnPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalTaxReturnPolicy item = GlobalTaxReturnPolicies.newGlobalTaxReturnPolicy("code-288", "name-391");
        GlobalTaxReturnPolicyView view = GlobalTaxReturnPolicyViews.toGlobalTaxReturnPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalTaxReturnPolicyViews.toGlobalTaxReturnPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
