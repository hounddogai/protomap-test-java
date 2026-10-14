package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingPurchaseCardPolicyViews {
    private PendingPurchaseCardPolicyViews() {}

    public static PendingPurchaseCardPolicyView toPendingPurchaseCardPolicyView(PendingPurchaseCardPolicy item) {
        return new PendingPurchaseCardPolicyView(
                item.getCode(),
                item.getLabel(),
                item.getCostCenter(),
                item.getExternalRef(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingPurchaseCardPolicyView> toPendingPurchaseCardPolicyViews(List<PendingPurchaseCardPolicy> items) {
        List<PendingPurchaseCardPolicyView> views = new ArrayList<>();
        for (PendingPurchaseCardPolicy item : items) {
            views.add(toPendingPurchaseCardPolicyView(item));
        }
        return views;
    }

    public static double sumPendingPurchaseCardPolicyView(PendingPurchaseCardPolicyView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedCreatedAt + (double) parsedDurationMinutes;
    }
}
