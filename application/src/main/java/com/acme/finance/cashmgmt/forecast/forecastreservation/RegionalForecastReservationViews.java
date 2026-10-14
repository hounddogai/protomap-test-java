package com.acme.finance.cashmgmt.forecast.forecastreservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalForecastReservationViews {
    private RegionalForecastReservationViews() {}

    public static RegionalForecastReservationView toRegionalForecastReservationView(RegionalForecastReservation item) {
        return new RegionalForecastReservationView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalForecastReservationView> toRegionalForecastReservationViews(List<RegionalForecastReservation> items) {
        List<RegionalForecastReservationView> views = new ArrayList<>();
        for (RegionalForecastReservation item : items) {
            views.add(toRegionalForecastReservationView(item));
        }
        return views;
    }

    public static double sumRegionalForecastReservationView(RegionalForecastReservationView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedDurationMinutes + parsedRate + (double) parsedSequence;
    }
}
