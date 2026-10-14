package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalStandalonePriceWindowViews {
    private SeasonalStandalonePriceWindowViews() {}

    public static SeasonalStandalonePriceWindowView toSeasonalStandalonePriceWindowView(SeasonalStandalonePriceWindow item) {
        return new SeasonalStandalonePriceWindowView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalStandalonePriceWindowView> toSeasonalStandalonePriceWindowViews(List<SeasonalStandalonePriceWindow> items) {
        List<SeasonalStandalonePriceWindowView> views = new ArrayList<>();
        for (SeasonalStandalonePriceWindow item : items) {
            views.add(toSeasonalStandalonePriceWindowView(item));
        }
        return views;
    }

    public static double sumSeasonalStandalonePriceWindowView(SeasonalStandalonePriceWindowView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedMinimum + (double) parsedGraceDays + (double) parsedAttempts;
    }
}
