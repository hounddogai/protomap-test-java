package com.acme.finance.revrec.billing.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingSnapshotViews {
    private BillingSnapshotViews() {}

    public static BillingSnapshotView toBillingSnapshotView(BillingSnapshot item) {
        return new BillingSnapshotView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getCreatedAt()),
                item.getSummary(),
                item.getGlAccount(),
                item.getChecksum(),
                Text.truncate(item.getFiscalPeriod(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getReviewer(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingSnapshotView> toBillingSnapshotViews(List<BillingSnapshot> items) {
        List<BillingSnapshotView> views = new ArrayList<>();
        for (BillingSnapshot item : items) {
            views.add(toBillingSnapshotView(item));
        }
        return views;
    }

    public static double sumBillingSnapshotView(BillingSnapshotView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedCreatedAt + parsedFxRate + parsedAmount;
    }
}
