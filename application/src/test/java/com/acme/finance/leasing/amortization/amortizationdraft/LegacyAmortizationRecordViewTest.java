package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyAmortizationRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyAmortizationRecord item = LegacyAmortizationRecords.newLegacyAmortizationRecord("code-732", "title-509");
        LegacyAmortizationRecordView view = LegacyAmortizationRecordViews.toLegacyAmortizationRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyAmortizationRecordViews.toLegacyAmortizationRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
