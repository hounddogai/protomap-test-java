package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardAllocationViews {
    private PurchaseCardAllocationViews() {}

    public static PurchaseCardAllocationView toPurchaseCardAllocationView(PurchaseCardAllocation item) {
        return new PurchaseCardAllocationView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardAllocationView> toPurchaseCardAllocationViews(List<PurchaseCardAllocation> items) {
        List<PurchaseCardAllocationView> views = new ArrayList<>();
        for (PurchaseCardAllocation item : items) {
            views.add(toPurchaseCardAllocationView(item));
        }
        return views;
    }

    public static double sumPurchaseCardAllocationView(PurchaseCardAllocationView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedAttempts + parsedInterestRate + parsedBudget;
    }
}
