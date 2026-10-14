package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalFilingSnapshotViews {
    private RegionalFilingSnapshotViews() {}

    public static RegionalFilingSnapshotView toRegionalFilingSnapshotView(RegionalFilingSnapshot item) {
        return new RegionalFilingSnapshotView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getContactEmail(), 40),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalFilingSnapshotView> toRegionalFilingSnapshotViews(List<RegionalFilingSnapshot> items) {
        List<RegionalFilingSnapshotView> views = new ArrayList<>();
        for (RegionalFilingSnapshot item : items) {
            views.add(toRegionalFilingSnapshotView(item));
        }
        return views;
    }

    public static double sumRegionalFilingSnapshotView(RegionalFilingSnapshotView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedValueDate + parsedFxRate + (double) parsedStartsAt;
    }
}
