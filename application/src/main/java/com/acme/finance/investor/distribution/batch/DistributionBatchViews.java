package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionBatchViews {
    private DistributionBatchViews() {}

    public static DistributionBatchView toDistributionBatchView(DistributionBatch item) {
        return new DistributionBatchView(
                item.getCode(),
                item.getLabel(),
                item.getContactEmail(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getExternalRef(), 80),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionBatchView> toDistributionBatchViews(List<DistributionBatch> items) {
        List<DistributionBatchView> views = new ArrayList<>();
        for (DistributionBatch item : items) {
            views.add(toDistributionBatchView(item));
        }
        return views;
    }

    public static double sumDistributionBatchView(DistributionBatchView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedScore = Double.parseDouble(view.score());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedFxRate + parsedScore + parsedThreshold;
    }
}
