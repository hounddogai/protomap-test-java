package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnPolicy item = TaxReturnPolicies.newTaxReturnPolicy("code-92", "title-41");
        TaxReturnPolicyView view = TaxReturnPolicyViews.toTaxReturnPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnPolicyViews.toTaxReturnPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
