package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictTaxReturnPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("code-489", "title-587");
        StrictTaxReturnPolicyView view = StrictTaxReturnPolicyViews.toStrictTaxReturnPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictTaxReturnPolicyViews.toStrictTaxReturnPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
