package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnSnapshotViews {
    private StatutoryReturnSnapshotViews() {}

    public static StatutoryReturnSnapshotView toStatutoryReturnSnapshotView(StatutoryReturnSnapshot item) {
        return new StatutoryReturnSnapshotView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getQuantity()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnSnapshotView> toStatutoryReturnSnapshotViews(List<StatutoryReturnSnapshot> items) {
        List<StatutoryReturnSnapshotView> views = new ArrayList<>();
        for (StatutoryReturnSnapshot item : items) {
            views.add(toStatutoryReturnSnapshotView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnSnapshotView(StatutoryReturnSnapshotView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedQuantity + parsedBudget;
    }
}
