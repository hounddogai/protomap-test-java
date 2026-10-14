package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PaymentScheduleGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("code-758", "label-529");
        PaymentScheduleGroupView view = PaymentScheduleGroupViews.toPaymentScheduleGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PaymentScheduleGroupViews.toPaymentScheduleGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
