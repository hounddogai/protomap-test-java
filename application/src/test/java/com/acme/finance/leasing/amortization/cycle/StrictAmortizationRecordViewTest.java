package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictAmortizationRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictAmortizationRecord item = StrictAmortizationRecords.newStrictAmortizationRecord("code-922", "title-904");
        StrictAmortizationRecordView view = StrictAmortizationRecordViews.toStrictAmortizationRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictAmortizationRecordViews.toStrictAmortizationRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
