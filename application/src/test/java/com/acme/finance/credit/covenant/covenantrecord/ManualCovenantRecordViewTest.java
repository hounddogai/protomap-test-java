package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualCovenantRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualCovenantRecord item = ManualCovenantRecords.newManualCovenantRecord("code-34", "title-601");
        ManualCovenantRecordView view = ManualCovenantRecordViews.toManualCovenantRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualCovenantRecordViews.toManualCovenantRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
