package com.acme.finance.leasing.paymentschedule.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleDraft item = PaymentScheduleDrafts.newPaymentScheduleDraft("code-423", "title-514");
        PaymentScheduleDraftView view = PaymentScheduleDraftViews.toPaymentScheduleDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleDraftViews.toPaymentScheduleDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
