package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("code-730", "label-219");
        TaxReturnRecordView view = TaxReturnRecordViews.toTaxReturnRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnRecordViews.toTaxReturnRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
