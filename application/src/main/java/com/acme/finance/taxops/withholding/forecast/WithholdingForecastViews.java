package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingForecastViews {
    private WithholdingForecastViews() {}

    public static WithholdingForecastView toWithholdingForecastView(WithholdingForecast item) {
        return new WithholdingForecastView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getValueDate()),
                item.getReviewer(),
                item.getSegment(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingForecastView> toWithholdingForecastViews(List<WithholdingForecast> items) {
        List<WithholdingForecastView> views = new ArrayList<>();
        for (WithholdingForecast item : items) {
            views.add(toWithholdingForecastView(item));
        }
        return views;
    }

    public static double sumWithholdingForecastView(WithholdingForecastView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedValueDate + (double) parsedRevision + (double) parsedTenorDays;
    }
}
