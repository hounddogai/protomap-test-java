package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualRecord item = AccrualRecords.newAccrualRecord("code-174", "title-947");
        AccrualRecordView view = AccrualRecordViews.toAccrualRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualRecordViews.toAccrualRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
