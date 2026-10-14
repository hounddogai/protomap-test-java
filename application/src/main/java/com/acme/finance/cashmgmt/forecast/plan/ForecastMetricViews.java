package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastMetricViews {
    private ForecastMetricViews() {}

    public static ForecastMetricView toForecastMetricView(ForecastMetric item) {
        return new ForecastMetricView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getCounterparty(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getExternalRef(), 64),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastMetricView> toForecastMetricViews(List<ForecastMetric> items) {
        List<ForecastMetricView> views = new ArrayList<>();
        for (ForecastMetric item : items) {
            views.add(toForecastMetricView(item));
        }
        return views;
    }

    public static double sumForecastMetricView(ForecastMetricView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedRatio + parsedRate + (double) parsedBookingDate;
    }
}
