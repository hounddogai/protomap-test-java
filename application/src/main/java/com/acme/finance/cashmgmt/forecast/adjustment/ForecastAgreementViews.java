package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastAgreementViews {
    private ForecastAgreementViews() {}

    public static ForecastAgreementView toForecastAgreementView(ForecastAgreement item) {
        return new ForecastAgreementView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getPhone(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastAgreementView> toForecastAgreementViews(List<ForecastAgreement> items) {
        List<ForecastAgreementView> views = new ArrayList<>();
        for (ForecastAgreement item : items) {
            views.add(toForecastAgreementView(item));
        }
        return views;
    }

    public static double sumForecastAgreementView(ForecastAgreementView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedFxRate + parsedWeight + (double) parsedStartsAt;
    }
}
