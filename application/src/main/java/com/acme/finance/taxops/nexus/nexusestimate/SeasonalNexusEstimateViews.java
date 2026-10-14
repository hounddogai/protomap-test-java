package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalNexusEstimateViews {
    private SeasonalNexusEstimateViews() {}

    public static SeasonalNexusEstimateView toSeasonalNexusEstimateView(SeasonalNexusEstimate item) {
        return new SeasonalNexusEstimateView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getLocale(),
                item.getUnit(),
                Integer.toString(item.getAttempts()),
                item.getExternalRef(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalNexusEstimateView> toSeasonalNexusEstimateViews(List<SeasonalNexusEstimate> items) {
        List<SeasonalNexusEstimateView> views = new ArrayList<>();
        for (SeasonalNexusEstimate item : items) {
            views.add(toSeasonalNexusEstimateView(item));
        }
        return views;
    }

    public static double sumSeasonalNexusEstimateView(SeasonalNexusEstimateView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedAttempts + (double) parsedBookingDate;
    }
}
