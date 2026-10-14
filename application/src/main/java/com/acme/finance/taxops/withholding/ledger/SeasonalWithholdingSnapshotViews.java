package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalWithholdingSnapshotViews {
    private SeasonalWithholdingSnapshotViews() {}

    public static SeasonalWithholdingSnapshotView toSeasonalWithholdingSnapshotView(SeasonalWithholdingSnapshot item) {
        return new SeasonalWithholdingSnapshotView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getCapacity()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalWithholdingSnapshotView> toSeasonalWithholdingSnapshotViews(List<SeasonalWithholdingSnapshot> items) {
        List<SeasonalWithholdingSnapshotView> views = new ArrayList<>();
        for (SeasonalWithholdingSnapshot item : items) {
            views.add(toSeasonalWithholdingSnapshotView(item));
        }
        return views;
    }

    public static double sumSeasonalWithholdingSnapshotView(SeasonalWithholdingSnapshotView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedMargin = Double.parseDouble(view.marginText());
        return (double) parsedPriority + parsedInterestRate + parsedMargin;
    }
}
