package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalProvisionProfileViews {
    private SeasonalProvisionProfileViews() {}

    public static SeasonalProvisionProfileView toSeasonalProvisionProfileView(SeasonalProvisionProfile item) {
        return new SeasonalProvisionProfileView(
                item.getCode(),
                item.getLabel(),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getReviewer(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalProvisionProfileView> toSeasonalProvisionProfileViews(List<SeasonalProvisionProfile> items) {
        List<SeasonalProvisionProfileView> views = new ArrayList<>();
        for (SeasonalProvisionProfile item : items) {
            views.add(toSeasonalProvisionProfileView(item));
        }
        return views;
    }

    public static double sumSeasonalProvisionProfileView(SeasonalProvisionProfileView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return parsedExposure + parsedThreshold + (double) parsedGraceDays;
    }
}
