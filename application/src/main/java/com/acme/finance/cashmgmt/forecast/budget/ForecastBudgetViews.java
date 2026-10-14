package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastBudgetViews {
    private ForecastBudgetViews() {}

    public static ForecastBudgetView toForecastBudgetView(ForecastBudget item) {
        return new ForecastBudgetView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getEntityCode(), 40),
                item.getOwnerId(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getTimezone(), 120),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastBudgetView> toForecastBudgetViews(List<ForecastBudget> items) {
        List<ForecastBudgetView> views = new ArrayList<>();
        for (ForecastBudget item : items) {
            views.add(toForecastBudgetView(item));
        }
        return views;
    }

    public static double sumForecastBudgetView(ForecastBudgetView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedBatchSize + (double) parsedCapacity + parsedScore;
    }
}
