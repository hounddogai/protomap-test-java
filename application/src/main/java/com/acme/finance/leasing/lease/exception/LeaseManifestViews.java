package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseManifestViews {
    private LeaseManifestViews() {}

    public static LeaseManifestView toLeaseManifestView(LeaseManifest item) {
        return new LeaseManifestView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getSummary(), 40),
                Integer.toString(item.getBatchSize()),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseManifestView> toLeaseManifestViews(List<LeaseManifest> items) {
        List<LeaseManifestView> views = new ArrayList<>();
        for (LeaseManifest item : items) {
            views.add(toLeaseManifestView(item));
        }
        return views;
    }

    public static double sumLeaseManifestView(LeaseManifestView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedDiscount = Double.parseDouble(view.discountText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedWeight + parsedDiscount + (double) parsedBatchSize;
    }
}
