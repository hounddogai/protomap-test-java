package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryPurchaseCardSnapshotViews {
    private PrimaryPurchaseCardSnapshotViews() {}

    public static PrimaryPurchaseCardSnapshotView toPrimaryPurchaseCardSnapshotView(PrimaryPurchaseCardSnapshot item) {
        return new PrimaryPurchaseCardSnapshotView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryPurchaseCardSnapshotView> toPrimaryPurchaseCardSnapshotViews(List<PrimaryPurchaseCardSnapshot> items) {
        List<PrimaryPurchaseCardSnapshotView> views = new ArrayList<>();
        for (PrimaryPurchaseCardSnapshot item : items) {
            views.add(toPrimaryPurchaseCardSnapshotView(item));
        }
        return views;
    }

    public static double sumPrimaryPurchaseCardSnapshotView(PrimaryPurchaseCardSnapshotView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedMargin + (double) parsedQuantity;
    }
}
