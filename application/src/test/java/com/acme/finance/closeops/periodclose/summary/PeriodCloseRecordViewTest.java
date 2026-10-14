package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseRecord item = PeriodCloseRecords.newPeriodCloseRecord("code-628", "label-635");
        PeriodCloseRecordView view = PeriodCloseRecordViews.toPeriodCloseRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseRecordViews.toPeriodCloseRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
