package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleProposalViews {
    private PaymentScheduleProposalViews() {}

    public static PaymentScheduleProposalView toPaymentScheduleProposalView(PaymentScheduleProposal item) {
        return new PaymentScheduleProposalView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleProposalView> toPaymentScheduleProposalViews(List<PaymentScheduleProposal> items) {
        List<PaymentScheduleProposalView> views = new ArrayList<>();
        for (PaymentScheduleProposal item : items) {
            views.add(toPaymentScheduleProposalView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleProposalView(PaymentScheduleProposalView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedAmount + parsedTaxRate + (double) parsedAttempts;
    }
}
