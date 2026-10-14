package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineBatch item = CreditLineBatches.newCreditLineBatch("code-955", "title-203");
        CreditLineBatchView view = CreditLineBatchViews.toCreditLineBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineBatchViews.toCreditLineBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
