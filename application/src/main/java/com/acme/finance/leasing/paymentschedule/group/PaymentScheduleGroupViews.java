package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleGroupViews {
    private PaymentScheduleGroupViews() {}

    public static PaymentScheduleGroupView toPaymentScheduleGroupView(PaymentScheduleGroup item) {
        return new PaymentScheduleGroupView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getReviewer(),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleGroupView> toPaymentScheduleGroupViews(List<PaymentScheduleGroup> items) {
        List<PaymentScheduleGroupView> views = new ArrayList<>();
        for (PaymentScheduleGroup item : items) {
            views.add(toPaymentScheduleGroupView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleGroupView(PaymentScheduleGroupView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedBudget;
    }
}
