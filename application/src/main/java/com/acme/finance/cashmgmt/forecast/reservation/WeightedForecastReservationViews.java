package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedForecastReservationViews {
    private WeightedForecastReservationViews() {}

    public static WeightedForecastReservationView toWeightedForecastReservationView(WeightedForecastReservation item) {
        return new WeightedForecastReservationView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getExternalRef(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getChannel(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedForecastReservationView> toWeightedForecastReservationViews(List<WeightedForecastReservation> items) {
        List<WeightedForecastReservationView> views = new ArrayList<>();
        for (WeightedForecastReservation item : items) {
            views.add(toWeightedForecastReservationView(item));
        }
        return views;
    }

    public static double sumWeightedForecastReservationView(WeightedForecastReservationView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedAmount + (double) parsedDurationMinutes + parsedDiscount;
    }
}
