package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultFilingManifestViews {
    private DefaultFilingManifestViews() {}

    public static DefaultFilingManifestView toDefaultFilingManifestView(DefaultFilingManifest item) {
        return new DefaultFilingManifestView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getChecksum(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getUnit(), 40),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultFilingManifestView> toDefaultFilingManifestViews(List<DefaultFilingManifest> items) {
        List<DefaultFilingManifestView> views = new ArrayList<>();
        for (DefaultFilingManifest item : items) {
            views.add(toDefaultFilingManifestView(item));
        }
        return views;
    }

    public static double sumDefaultFilingManifestView(DefaultFilingManifestView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        return (double) parsedExpiresAt + parsedRate + (double) parsedWindowDays;
    }
}
