package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalDistributionSnapshotViews {
    private SeasonalDistributionSnapshotViews() {}

    public static SeasonalDistributionSnapshotView toSeasonalDistributionSnapshotView(SeasonalDistributionSnapshot item) {
        return new SeasonalDistributionSnapshotView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getSummary(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalDistributionSnapshotView> toSeasonalDistributionSnapshotViews(List<SeasonalDistributionSnapshot> items) {
        List<SeasonalDistributionSnapshotView> views = new ArrayList<>();
        for (SeasonalDistributionSnapshot item : items) {
            views.add(toSeasonalDistributionSnapshotView(item));
        }
        return views;
    }

    public static double sumSeasonalDistributionSnapshotView(SeasonalDistributionSnapshotView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedAttempts;
    }
}
