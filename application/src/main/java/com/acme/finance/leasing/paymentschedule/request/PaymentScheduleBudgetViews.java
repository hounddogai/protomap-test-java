package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleBudgetViews {
    private PaymentScheduleBudgetViews() {}

    public static PaymentScheduleBudgetView toPaymentScheduleBudgetView(PaymentScheduleBudget item) {
        return new PaymentScheduleBudgetView(
                item.getCode(),
                item.getTitle(),
                item.getEntityCode(),
                item.getSegment(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getRegion(),
                Integer.toString(item.getQuantity()),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleBudgetView> toPaymentScheduleBudgetViews(List<PaymentScheduleBudget> items) {
        List<PaymentScheduleBudgetView> views = new ArrayList<>();
        for (PaymentScheduleBudget item : items) {
            views.add(toPaymentScheduleBudgetView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleBudgetView(PaymentScheduleBudgetView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedEndsAt + parsedInterestRate + (double) parsedQuantity;
    }
}
