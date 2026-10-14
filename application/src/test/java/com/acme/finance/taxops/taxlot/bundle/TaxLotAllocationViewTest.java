package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotAllocation item = TaxLotAllocations.newTaxLotAllocation("code-966", "name-279");
        TaxLotAllocationView view = TaxLotAllocationViews.toTaxLotAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotAllocationViews.toTaxLotAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
