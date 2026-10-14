package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VendorSpendPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VendorSpendPreference item = VendorSpendPreferences.newVendorSpendPreference("code-570", "name-277");
        VendorSpendPreferenceView view = VendorSpendPreferenceViews.toVendorSpendPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VendorSpendPreferenceViews.toVendorSpendPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
