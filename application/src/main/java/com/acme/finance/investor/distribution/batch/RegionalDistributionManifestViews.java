package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalDistributionManifestViews {
    private RegionalDistributionManifestViews() {}

    public static RegionalDistributionManifestView toRegionalDistributionManifestView(RegionalDistributionManifest item) {
        return new RegionalDistributionManifestView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getCategory(), 64),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalDistributionManifestView> toRegionalDistributionManifestViews(List<RegionalDistributionManifest> items) {
        List<RegionalDistributionManifestView> views = new ArrayList<>();
        for (RegionalDistributionManifest item : items) {
            views.add(toRegionalDistributionManifestView(item));
        }
        return views;
    }

    public static double sumRegionalDistributionManifestView(RegionalDistributionManifestView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedRevision + (double) parsedBatchSize + (double) parsedSequence;
    }
}
