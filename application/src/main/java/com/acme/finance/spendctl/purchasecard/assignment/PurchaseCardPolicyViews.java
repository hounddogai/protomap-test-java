package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardPolicyViews {
    private PurchaseCardPolicyViews() {}

    public static PurchaseCardPolicyView toPurchaseCardPolicyView(PurchaseCardPolicy item) {
        return new PurchaseCardPolicyView(
                item.getCode(),
                item.getTitle(),
                item.getCategory(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardPolicyView> toPurchaseCardPolicyViews(List<PurchaseCardPolicy> items) {
        List<PurchaseCardPolicyView> views = new ArrayList<>();
        for (PurchaseCardPolicy item : items) {
            views.add(toPurchaseCardPolicyView(item));
        }
        return views;
    }

    public static double sumPurchaseCardPolicyView(PurchaseCardPolicyView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedBatchSize + parsedBudget + (double) parsedSequence;
    }
}
