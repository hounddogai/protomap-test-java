package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalForecastMetricViews {
    private SeasonalForecastMetricViews() {}

    public static SeasonalForecastMetricView toSeasonalForecastMetricView(SeasonalForecastMetric item) {
        return new SeasonalForecastMetricView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getExternalRef(),
                Text.truncate(item.getTimezone(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalForecastMetricView> toSeasonalForecastMetricViews(List<SeasonalForecastMetric> items) {
        List<SeasonalForecastMetricView> views = new ArrayList<>();
        for (SeasonalForecastMetric item : items) {
            views.add(toSeasonalForecastMetricView(item));
        }
        return views;
    }

    public static double sumSeasonalForecastMetricView(SeasonalForecastMetricView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedGraceDays + parsedTaxRate;
    }
}
