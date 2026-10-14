package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureManifestViews {
    private ExposureManifestViews() {}

    public static ExposureManifestView toExposureManifestView(ExposureManifest item) {
        return new ExposureManifestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getTitle(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureManifestView> toExposureManifestViews(List<ExposureManifest> items) {
        List<ExposureManifestView> views = new ArrayList<>();
        for (ExposureManifest item : items) {
            views.add(toExposureManifestView(item));
        }
        return views;
    }

    public static double sumExposureManifestView(ExposureManifestView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedBatchSize + parsedBudget + parsedWeight;
    }
}
