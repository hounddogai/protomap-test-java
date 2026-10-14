package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientRemeasurementLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("code-681", "label-149");
        LenientRemeasurementLedgerView view = LenientRemeasurementLedgerViews.toLenientRemeasurementLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientRemeasurementLedgerViews.toLenientRemeasurementLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
