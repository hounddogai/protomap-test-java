package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalFilingClaimViews {
    private SeasonalFilingClaimViews() {}

    public static SeasonalFilingClaimView toSeasonalFilingClaimView(SeasonalFilingClaim item) {
        return new SeasonalFilingClaimView(
                item.getCode(),
                item.getName(),
                item.getExternalRef(),
                Integer.toString(item.getBookingDate()),
                item.getTimezone(),
                item.getTitle(),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalFilingClaimView> toSeasonalFilingClaimViews(List<SeasonalFilingClaim> items) {
        List<SeasonalFilingClaimView> views = new ArrayList<>();
        for (SeasonalFilingClaim item : items) {
            views.add(toSeasonalFilingClaimView(item));
        }
        return views;
    }

    public static double sumSeasonalFilingClaimView(SeasonalFilingClaimView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedBookingDate + parsedFxRate;
    }
}
