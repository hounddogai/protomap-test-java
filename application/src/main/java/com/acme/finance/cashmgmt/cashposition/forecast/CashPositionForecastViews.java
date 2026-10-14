package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionForecastViews {
    private CashPositionForecastViews() {}

    public static CashPositionForecastView toCashPositionForecastView(CashPositionForecast item) {
        return new CashPositionForecastView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getReviewer(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionForecastView> toCashPositionForecastViews(List<CashPositionForecast> items) {
        List<CashPositionForecastView> views = new ArrayList<>();
        for (CashPositionForecast item : items) {
            views.add(toCashPositionForecastView(item));
        }
        return views;
    }

    public static double sumCashPositionForecastView(CashPositionForecastView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedMargin + parsedPrincipal;
    }
}
