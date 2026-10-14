package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("code-713", "label-39");
        PaymentScheduleSnapshotView view = PaymentScheduleSnapshotViews.toPaymentScheduleSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleSnapshotViews.toPaymentScheduleSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
