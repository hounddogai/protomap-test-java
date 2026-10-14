package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationSnapshotViews {
    private ReconciliationSnapshotViews() {}

    public static ReconciliationSnapshotView toReconciliationSnapshotView(ReconciliationSnapshot item) {
        return new ReconciliationSnapshotView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getExternalRef(), 40),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getRetries()),
                item.getUnit(),
                item.getSource(),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationSnapshotView> toReconciliationSnapshotViews(List<ReconciliationSnapshot> items) {
        List<ReconciliationSnapshotView> views = new ArrayList<>();
        for (ReconciliationSnapshot item : items) {
            views.add(toReconciliationSnapshotView(item));
        }
        return views;
    }

    public static double sumReconciliationSnapshotView(ReconciliationSnapshotView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return (double) parsedVersion + (double) parsedCapacity + (double) parsedRetries;
    }
}
