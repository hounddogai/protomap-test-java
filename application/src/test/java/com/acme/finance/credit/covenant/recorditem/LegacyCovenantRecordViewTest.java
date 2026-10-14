package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyCovenantRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyCovenantRecord item = LegacyCovenantRecords.newLegacyCovenantRecord("code-84", "title-423");
        LegacyCovenantRecordView view = LegacyCovenantRecordViews.toLegacyCovenantRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyCovenantRecordViews.toLegacyCovenantRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
