package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("code-666", "name-816");
        TaxLotRequestView view = TaxLotRequestViews.toTaxLotRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotRequestViews.toTaxLotRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
