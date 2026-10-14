package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveReceiptRequestViews {
    private AdaptiveReceiptRequestViews() {}

    public static AdaptiveReceiptRequestView toAdaptiveReceiptRequestView(AdaptiveReceiptRequest item) {
        return new AdaptiveReceiptRequestView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveReceiptRequestView> toAdaptiveReceiptRequestViews(List<AdaptiveReceiptRequest> items) {
        List<AdaptiveReceiptRequestView> views = new ArrayList<>();
        for (AdaptiveReceiptRequest item : items) {
            views.add(toAdaptiveReceiptRequestView(item));
        }
        return views;
    }

    public static double sumAdaptiveReceiptRequestView(AdaptiveReceiptRequestView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedAttempts + parsedBudget + parsedAmount;
    }
}
