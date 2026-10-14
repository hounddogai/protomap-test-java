package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedHeadcountPlanManifestViews {
    private BatchedHeadcountPlanManifestViews() {}

    public static BatchedHeadcountPlanManifestView toBatchedHeadcountPlanManifestView(BatchedHeadcountPlanManifest item) {
        return new BatchedHeadcountPlanManifestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedHeadcountPlanManifestView> toBatchedHeadcountPlanManifestViews(List<BatchedHeadcountPlanManifest> items) {
        List<BatchedHeadcountPlanManifestView> views = new ArrayList<>();
        for (BatchedHeadcountPlanManifest item : items) {
            views.add(toBatchedHeadcountPlanManifestView(item));
        }
        return views;
    }

    public static double sumBatchedHeadcountPlanManifestView(BatchedHeadcountPlanManifestView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedRetries + parsedCost + (double) parsedExpiresAt;
    }
}
