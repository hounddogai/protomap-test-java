package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualNavRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("code-712", "name-572");
        ManualNavRecordView view = ManualNavRecordViews.toManualNavRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualNavRecordViews.toManualNavRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
