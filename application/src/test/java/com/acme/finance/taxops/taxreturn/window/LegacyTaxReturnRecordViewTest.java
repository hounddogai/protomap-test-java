package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyTaxReturnRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("code-210", "title-776");
        LegacyTaxReturnRecordView view = LegacyTaxReturnRecordViews.toLegacyTaxReturnRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyTaxReturnRecordViews.toLegacyTaxReturnRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
