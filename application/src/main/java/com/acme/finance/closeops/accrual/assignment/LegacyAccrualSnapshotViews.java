package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAccrualSnapshotViews {
    private LegacyAccrualSnapshotViews() {}

    public static LegacyAccrualSnapshotView toLegacyAccrualSnapshotView(LegacyAccrualSnapshot item) {
        return new LegacyAccrualSnapshotView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAccrualSnapshotView> toLegacyAccrualSnapshotViews(List<LegacyAccrualSnapshot> items) {
        List<LegacyAccrualSnapshotView> views = new ArrayList<>();
        for (LegacyAccrualSnapshot item : items) {
            views.add(toLegacyAccrualSnapshotView(item));
        }
        return views;
    }

    public static double sumLegacyAccrualSnapshotView(LegacyAccrualSnapshotView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return parsedFxRate + parsedDiscount;
    }
}
