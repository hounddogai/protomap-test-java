package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardClaimViews {
    private PurchaseCardClaimViews() {}

    public static PurchaseCardClaimView toPurchaseCardClaimView(PurchaseCardClaim item) {
        return new PurchaseCardClaimView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardClaimView> toPurchaseCardClaimViews(List<PurchaseCardClaim> items) {
        List<PurchaseCardClaimView> views = new ArrayList<>();
        for (PurchaseCardClaim item : items) {
            views.add(toPurchaseCardClaimView(item));
        }
        return views;
    }

    public static double sumPurchaseCardClaimView(PurchaseCardClaimView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedMargin + parsedFxRate + (double) parsedCreatedAt;
    }
}
