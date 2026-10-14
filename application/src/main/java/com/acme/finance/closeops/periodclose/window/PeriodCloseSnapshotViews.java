package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseSnapshotViews {
    private PeriodCloseSnapshotViews() {}

    public static PeriodCloseSnapshotView toPeriodCloseSnapshotView(PeriodCloseSnapshot item) {
        return new PeriodCloseSnapshotView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getCapacity()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getLedgerCode(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseSnapshotView> toPeriodCloseSnapshotViews(List<PeriodCloseSnapshot> items) {
        List<PeriodCloseSnapshotView> views = new ArrayList<>();
        for (PeriodCloseSnapshot item : items) {
            views.add(toPeriodCloseSnapshotView(item));
        }
        return views;
    }

    public static double sumPeriodCloseSnapshotView(PeriodCloseSnapshotView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedMargin = Double.parseDouble(view.marginText());
        return (double) parsedTenorDays + (double) parsedCapacity + parsedMargin;
    }
}
