package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyStatutoryReturnSnapshotViews {
    private LegacyStatutoryReturnSnapshotViews() {}

    public static LegacyStatutoryReturnSnapshotView toLegacyStatutoryReturnSnapshotView(LegacyStatutoryReturnSnapshot item) {
        return new LegacyStatutoryReturnSnapshotView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getReviewer(), 80),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.isActive()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyStatutoryReturnSnapshotView> toLegacyStatutoryReturnSnapshotViews(List<LegacyStatutoryReturnSnapshot> items) {
        List<LegacyStatutoryReturnSnapshotView> views = new ArrayList<>();
        for (LegacyStatutoryReturnSnapshot item : items) {
            views.add(toLegacyStatutoryReturnSnapshotView(item));
        }
        return views;
    }

    public static double sumLegacyStatutoryReturnSnapshotView(LegacyStatutoryReturnSnapshotView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedValueDate + parsedRate + parsedBudget;
    }
}
