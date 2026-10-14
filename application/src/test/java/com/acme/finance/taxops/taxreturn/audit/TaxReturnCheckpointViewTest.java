package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("code-225", "name-398");
        TaxReturnCheckpointView view = TaxReturnCheckpointViews.toTaxReturnCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnCheckpointViews.toTaxReturnCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
