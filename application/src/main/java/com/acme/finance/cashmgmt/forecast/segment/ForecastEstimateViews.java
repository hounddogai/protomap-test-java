package com.acme.finance.cashmgmt.forecast.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastEstimateViews {
    private ForecastEstimateViews() {}

    public static ForecastEstimateView toForecastEstimateView(ForecastEstimate item) {
        return new ForecastEstimateView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.valueOf(item.isActive()),
                Integer.toString(item.getTenorDays()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastEstimateView> toForecastEstimateViews(List<ForecastEstimate> items) {
        List<ForecastEstimateView> views = new ArrayList<>();
        for (ForecastEstimate item : items) {
            views.add(toForecastEstimateView(item));
        }
        return views;
    }

    public static double sumForecastEstimateView(ForecastEstimateView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedTenorDays;
    }
}
