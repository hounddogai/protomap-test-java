package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleMilestoneViews {
    private PaymentScheduleMilestoneViews() {}

    public static PaymentScheduleMilestoneView toPaymentScheduleMilestoneView(PaymentScheduleMilestone item) {
        return new PaymentScheduleMilestoneView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getInvoiceRef(), 120),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleMilestoneView> toPaymentScheduleMilestoneViews(List<PaymentScheduleMilestone> items) {
        List<PaymentScheduleMilestoneView> views = new ArrayList<>();
        for (PaymentScheduleMilestone item : items) {
            views.add(toPaymentScheduleMilestoneView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleMilestoneView(PaymentScheduleMilestoneView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedMinimum + parsedInterestRate + (double) parsedCreatedAt;
    }
}
