package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionManifestViews {
    private DistributionManifestViews() {}

    public static DistributionManifestView toDistributionManifestView(DistributionManifest item) {
        return new DistributionManifestView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getFiscalPeriod(), 64),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionManifestView> toDistributionManifestViews(List<DistributionManifest> items) {
        List<DistributionManifestView> views = new ArrayList<>();
        for (DistributionManifest item : items) {
            views.add(toDistributionManifestView(item));
        }
        return views;
    }

    public static double sumDistributionManifestView(DistributionManifestView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedScore + (double) parsedTenorDays + parsedFxRate;
    }
}
