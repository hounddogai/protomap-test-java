package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalTaxReturnProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("code-703", "title-323");
        RegionalTaxReturnProfileView view = RegionalTaxReturnProfileViews.toRegionalTaxReturnProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalTaxReturnProfileViews.toRegionalTaxReturnProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
