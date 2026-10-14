package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalExposureManifestViews {
    private RegionalExposureManifestViews() {}

    public static RegionalExposureManifestView toRegionalExposureManifestView(RegionalExposureManifest item) {
        return new RegionalExposureManifestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalExposureManifestView> toRegionalExposureManifestViews(List<RegionalExposureManifest> items) {
        List<RegionalExposureManifestView> views = new ArrayList<>();
        for (RegionalExposureManifest item : items) {
            views.add(toRegionalExposureManifestView(item));
        }
        return views;
    }

    public static double sumRegionalExposureManifestView(RegionalExposureManifestView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return (double) parsedWindowDays + parsedBudget + parsedDiscount;
    }
}
