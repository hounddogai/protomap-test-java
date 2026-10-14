package com.acme.finance.taxops.taxlot.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotProfile item = TaxLotProfiles.newTaxLotProfile("code-824", "title-779");
        TaxLotProfileView view = TaxLotProfileViews.toTaxLotProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotProfileViews.toTaxLotProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
