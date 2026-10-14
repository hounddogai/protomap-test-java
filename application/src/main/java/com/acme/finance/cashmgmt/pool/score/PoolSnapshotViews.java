package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolSnapshotViews {
    private PoolSnapshotViews() {}

    public static PoolSnapshotView toPoolSnapshotView(PoolSnapshot item) {
        return new PoolSnapshotView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getPhone(), 120),
                Integer.toString(item.getRetries()),
                item.getChecksum(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getOwnerId(), 40),
                Text.truncate(item.getUnit(), 80),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getInvoiceRef(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolSnapshotView> toPoolSnapshotViews(List<PoolSnapshot> items) {
        List<PoolSnapshotView> views = new ArrayList<>();
        for (PoolSnapshot item : items) {
            views.add(toPoolSnapshotView(item));
        }
        return views;
    }

    public static double sumPoolSnapshotView(PoolSnapshotView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedRetries + parsedBudget + (double) parsedQuantity;
    }
}
