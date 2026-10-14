package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("code-886", "label-798");
        PaymentScheduleMilestoneView view = PaymentScheduleMilestoneViews.toPaymentScheduleMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleMilestoneViews.toPaymentScheduleMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
