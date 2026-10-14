package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedRemeasurementLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedRemeasurementLedger item = WeightedRemeasurementLedgers.newWeightedRemeasurementLedger("code-716", "name-989");
        WeightedRemeasurementLedgerView view = WeightedRemeasurementLedgerViews.toWeightedRemeasurementLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedRemeasurementLedgerViews.toWeightedRemeasurementLedgerViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
