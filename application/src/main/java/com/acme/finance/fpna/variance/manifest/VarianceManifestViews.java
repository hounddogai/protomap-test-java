package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceManifestViews {
    private VarianceManifestViews() {}

    public static VarianceManifestView toVarianceManifestView(VarianceManifest item) {
        return new VarianceManifestView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isPinned()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceManifestView> toVarianceManifestViews(List<VarianceManifest> items) {
        List<VarianceManifestView> views = new ArrayList<>();
        for (VarianceManifest item : items) {
            views.add(toVarianceManifestView(item));
        }
        return views;
    }

    public static double sumVarianceManifestView(VarianceManifestView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
