package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalCapitalCallReservationViews {
    private SeasonalCapitalCallReservationViews() {}

    public static SeasonalCapitalCallReservationView toSeasonalCapitalCallReservationView(SeasonalCapitalCallReservation item) {
        return new SeasonalCapitalCallReservationView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalCapitalCallReservationView> toSeasonalCapitalCallReservationViews(List<SeasonalCapitalCallReservation> items) {
        List<SeasonalCapitalCallReservationView> views = new ArrayList<>();
        for (SeasonalCapitalCallReservation item : items) {
            views.add(toSeasonalCapitalCallReservationView(item));
        }
        return views;
    }

    public static double sumSeasonalCapitalCallReservationView(SeasonalCapitalCallReservationView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return (double) parsedStartsAt + (double) parsedLimit + parsedMaximum;
    }
}
