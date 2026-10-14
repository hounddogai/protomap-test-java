package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualVarianceManifestViews {
    private ManualVarianceManifestViews() {}

    public static ManualVarianceManifestView toManualVarianceManifestView(ManualVarianceManifest item) {
        return new ManualVarianceManifestView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isPinned()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualVarianceManifestView> toManualVarianceManifestViews(List<ManualVarianceManifest> items) {
        List<ManualVarianceManifestView> views = new ArrayList<>();
        for (ManualVarianceManifest item : items) {
            views.add(toManualVarianceManifestView(item));
        }
        return views;
    }

    public static double sumManualVarianceManifestView(ManualVarianceManifestView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedBudget + parsedCost + (double) parsedStartsAt;
    }
}
