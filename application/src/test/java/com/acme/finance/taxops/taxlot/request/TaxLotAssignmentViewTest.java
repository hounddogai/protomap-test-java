package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotAssignment item = TaxLotAssignments.newTaxLotAssignment("code-150", "name-75");
        TaxLotAssignmentView view = TaxLotAssignmentViews.toTaxLotAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotAssignmentViews.toTaxLotAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
