package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallForecastViews {
    private CapitalCallForecastViews() {}

    public static CapitalCallForecastView toCapitalCallForecastView(CapitalCallForecast item) {
        return new CapitalCallForecastView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getGlAccount(), 120),
                Integer.toString(item.getTenorDays()),
                item.getRegion(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallForecastView> toCapitalCallForecastViews(List<CapitalCallForecast> items) {
        List<CapitalCallForecastView> views = new ArrayList<>();
        for (CapitalCallForecast item : items) {
            views.add(toCapitalCallForecastView(item));
        }
        return views;
    }

    public static double sumCapitalCallForecastView(CapitalCallForecastView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedStartsAt + parsedCeiling + (double) parsedTenorDays;
    }
}
