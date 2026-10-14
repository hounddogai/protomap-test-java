package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveForecastRuleViews {
    private AdaptiveForecastRuleViews() {}

    public static AdaptiveForecastRuleView toAdaptiveForecastRuleView(AdaptiveForecastRule item) {
        return new AdaptiveForecastRuleView(
                item.getCode(),
                item.getName(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveForecastRuleView> toAdaptiveForecastRuleViews(List<AdaptiveForecastRule> items) {
        List<AdaptiveForecastRuleView> views = new ArrayList<>();
        for (AdaptiveForecastRule item : items) {
            views.add(toAdaptiveForecastRuleView(item));
        }
        return views;
    }

    public static double sumAdaptiveForecastRuleView(AdaptiveForecastRuleView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedBudget + parsedCeiling + parsedRatio;
    }
}
