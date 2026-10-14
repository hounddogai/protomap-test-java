package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("code-268", "name-50");
        VendorSpendRuleView view = VendorSpendRuleViews.toVendorSpendRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendRuleViews.toVendorSpendRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
