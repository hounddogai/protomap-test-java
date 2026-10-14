package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleBundleViews {
    private PaymentScheduleBundleViews() {}

    public static PaymentScheduleBundleView toPaymentScheduleBundleView(PaymentScheduleBundle item) {
        return new PaymentScheduleBundleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleBundleView> toPaymentScheduleBundleViews(List<PaymentScheduleBundle> items) {
        List<PaymentScheduleBundleView> views = new ArrayList<>();
        for (PaymentScheduleBundle item : items) {
            views.add(toPaymentScheduleBundleView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleBundleView(PaymentScheduleBundleView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedBudget + parsedWeight + parsedTaxRate;
    }
}
