package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingTaxReturnRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingTaxReturnRecord item = PendingTaxReturnRecords.newPendingTaxReturnRecord("code-895", "title-675");
        PendingTaxReturnRecordView view = PendingTaxReturnRecordViews.toPendingTaxReturnRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingTaxReturnRecordViews.toPendingTaxReturnRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
