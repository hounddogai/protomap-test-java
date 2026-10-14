package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredDeferralSnapshotViews {
    private TieredDeferralSnapshotViews() {}

    public static TieredDeferralSnapshotView toTieredDeferralSnapshotView(TieredDeferralSnapshot item) {
        return new TieredDeferralSnapshotView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredDeferralSnapshotView> toTieredDeferralSnapshotViews(List<TieredDeferralSnapshot> items) {
        List<TieredDeferralSnapshotView> views = new ArrayList<>();
        for (TieredDeferralSnapshot item : items) {
            views.add(toTieredDeferralSnapshotView(item));
        }
        return views;
    }

    public static double sumTieredDeferralSnapshotView(TieredDeferralSnapshotView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedCost + (double) parsedStartsAt + parsedMinimum;
    }
}
