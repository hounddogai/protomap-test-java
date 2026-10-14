package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralSnapshotViews {
    private DeferralSnapshotViews() {}

    public static DeferralSnapshotView toDeferralSnapshotView(DeferralSnapshot item) {
        return new DeferralSnapshotView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getOwnerId(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralSnapshotView> toDeferralSnapshotViews(List<DeferralSnapshot> items) {
        List<DeferralSnapshotView> views = new ArrayList<>();
        for (DeferralSnapshot item : items) {
            views.add(toDeferralSnapshotView(item));
        }
        return views;
    }

    public static double sumDeferralSnapshotView(DeferralSnapshotView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedMinimum + parsedPrincipal + parsedInterestRate;
    }
}
