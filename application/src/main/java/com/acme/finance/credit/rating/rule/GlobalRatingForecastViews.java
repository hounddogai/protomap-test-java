package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalRatingForecastViews {
    private GlobalRatingForecastViews() {}

    public static GlobalRatingForecastView toGlobalRatingForecastView(GlobalRatingForecast item) {
        return new GlobalRatingForecastView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getUnit(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getRegion(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getSource(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalRatingForecastView> toGlobalRatingForecastViews(List<GlobalRatingForecast> items) {
        List<GlobalRatingForecastView> views = new ArrayList<>();
        for (GlobalRatingForecast item : items) {
            views.add(toGlobalRatingForecastView(item));
        }
        return views;
    }

    public static double sumGlobalRatingForecastView(GlobalRatingForecastView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedCost + parsedFxRate + parsedRatio;
    }
}
