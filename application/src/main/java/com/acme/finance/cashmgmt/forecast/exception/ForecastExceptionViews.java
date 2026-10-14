package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastExceptionViews {
    private ForecastExceptionViews() {}

    public static ForecastExceptionView toForecastExceptionView(ForecastException item) {
        return new ForecastExceptionView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getWindowDays()),
                item.getSource(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastExceptionView> toForecastExceptionViews(List<ForecastException> items) {
        List<ForecastExceptionView> views = new ArrayList<>();
        for (ForecastException item : items) {
            views.add(toForecastExceptionView(item));
        }
        return views;
    }

    public static double sumForecastExceptionView(ForecastExceptionView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedCeiling + parsedBudget + (double) parsedWindowDays;
    }
}
