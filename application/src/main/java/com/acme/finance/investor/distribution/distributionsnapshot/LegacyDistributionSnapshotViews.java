package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyDistributionSnapshotViews {
    private LegacyDistributionSnapshotViews() {}

    public static LegacyDistributionSnapshotView toLegacyDistributionSnapshotView(LegacyDistributionSnapshot item) {
        return new LegacyDistributionSnapshotView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getSequence()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCurrency(),
                item.getSource(),
                Integer.toString(item.getRetries()),
                item.getDescription(),
                Text.truncate(item.getContactEmail(), 80),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyDistributionSnapshotView> toLegacyDistributionSnapshotViews(List<LegacyDistributionSnapshot> items) {
        List<LegacyDistributionSnapshotView> views = new ArrayList<>();
        for (LegacyDistributionSnapshot item : items) {
            views.add(toLegacyDistributionSnapshotView(item));
        }
        return views;
    }

    public static double sumLegacyDistributionSnapshotView(LegacyDistributionSnapshotView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return (double) parsedSequence + parsedCost + (double) parsedRetries;
    }
}
