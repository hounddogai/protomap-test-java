package com.acme.finance.leasing.renewal.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualRenewalForecastViews {
    private ManualRenewalForecastViews() {}

    public static ManualRenewalForecastView toManualRenewalForecastView(ManualRenewalForecast item) {
        return new ManualRenewalForecastView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualRenewalForecastView> toManualRenewalForecastViews(List<ManualRenewalForecast> items) {
        List<ManualRenewalForecastView> views = new ArrayList<>();
        for (ManualRenewalForecast item : items) {
            views.add(toManualRenewalForecastView(item));
        }
        return views;
    }

    public static double sumManualRenewalForecastView(ManualRenewalForecastView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedFxRate + (double) parsedPriority + parsedInterestRate;
    }
}
