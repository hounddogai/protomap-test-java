package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardDigestViews {
    private PurchaseCardDigestViews() {}

    public static PurchaseCardDigestView toPurchaseCardDigestView(PurchaseCardDigest item) {
        return new PurchaseCardDigestView(
                item.getCode(),
                item.getName(),
                item.getExternalRef(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getChannel(), 64),
                String.valueOf(item.isArchived()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardDigestView> toPurchaseCardDigestViews(List<PurchaseCardDigest> items) {
        List<PurchaseCardDigestView> views = new ArrayList<>();
        for (PurchaseCardDigest item : items) {
            views.add(toPurchaseCardDigestView(item));
        }
        return views;
    }

    public static double sumPurchaseCardDigestView(PurchaseCardDigestView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedCapacity + parsedBudget + parsedCeiling;
    }
}
