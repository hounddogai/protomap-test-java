package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalLeaseManifestViews {
    private GlobalLeaseManifestViews() {}

    public static GlobalLeaseManifestView toGlobalLeaseManifestView(GlobalLeaseManifest item) {
        return new GlobalLeaseManifestView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalLeaseManifestView> toGlobalLeaseManifestViews(List<GlobalLeaseManifest> items) {
        List<GlobalLeaseManifestView> views = new ArrayList<>();
        for (GlobalLeaseManifest item : items) {
            views.add(toGlobalLeaseManifestView(item));
        }
        return views;
    }

    public static double sumGlobalLeaseManifestView(GlobalLeaseManifestView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedScore + (double) parsedValueDate + parsedMinimum;
    }
}
