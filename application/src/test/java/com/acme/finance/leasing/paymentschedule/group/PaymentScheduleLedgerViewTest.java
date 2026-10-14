package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleLedger item = PaymentScheduleLedgers.newPaymentScheduleLedger("code-824", "name-285");
        PaymentScheduleLedgerView view = PaymentScheduleLedgerViews.toPaymentScheduleLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleLedgerViews.toPaymentScheduleLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
