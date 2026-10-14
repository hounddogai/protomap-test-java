package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallManifestViews {
    private CapitalCallManifestViews() {}

    public static CapitalCallManifestView toCapitalCallManifestView(CapitalCallManifest item) {
        return new CapitalCallManifestView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 80),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallManifestView> toCapitalCallManifestViews(List<CapitalCallManifest> items) {
        List<CapitalCallManifestView> views = new ArrayList<>();
        for (CapitalCallManifest item : items) {
            views.add(toCapitalCallManifestView(item));
        }
        return views;
    }

    public static double sumCapitalCallManifestView(CapitalCallManifestView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedMargin + parsedCeiling;
    }
}
