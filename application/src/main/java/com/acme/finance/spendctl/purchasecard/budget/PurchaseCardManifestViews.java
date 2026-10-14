package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardManifestViews {
    private PurchaseCardManifestViews() {}

    public static PurchaseCardManifestView toPurchaseCardManifestView(PurchaseCardManifest item) {
        return new PurchaseCardManifestView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getChannel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardManifestView> toPurchaseCardManifestViews(List<PurchaseCardManifest> items) {
        List<PurchaseCardManifestView> views = new ArrayList<>();
        for (PurchaseCardManifest item : items) {
            views.add(toPurchaseCardManifestView(item));
        }
        return views;
    }

    public static double sumPurchaseCardManifestView(PurchaseCardManifestView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedLimit = Integer.parseInt(view.limitText());
        return parsedCost + parsedRate + (double) parsedLimit;
    }
}
