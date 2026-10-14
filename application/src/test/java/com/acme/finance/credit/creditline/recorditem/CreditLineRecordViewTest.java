package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("code-990", "name-779");
        CreditLineRecordView view = CreditLineRecordViews.toCreditLineRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineRecordViews.toCreditLineRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
