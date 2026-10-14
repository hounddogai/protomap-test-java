package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredTaxReturnPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredTaxReturnPolicy item = TieredTaxReturnPolicies.newTieredTaxReturnPolicy("code-920", "label-272");
        TieredTaxReturnPolicyView view = TieredTaxReturnPolicyViews.toTieredTaxReturnPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredTaxReturnPolicyViews.toTieredTaxReturnPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
