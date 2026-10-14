package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualForecastDraftViews {
    private ManualForecastDraftViews() {}

    public static ManualForecastDraftView toManualForecastDraftView(ManualForecastDraft item) {
        return new ManualForecastDraftView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getExternalRef(),
                item.getCounterparty(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getRegion(), 80),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualForecastDraftView> toManualForecastDraftViews(List<ManualForecastDraft> items) {
        List<ManualForecastDraftView> views = new ArrayList<>();
        for (ManualForecastDraft item : items) {
            views.add(toManualForecastDraftView(item));
        }
        return views;
    }

    public static double sumManualForecastDraftView(ManualForecastDraftView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedLimit + parsedInterestRate;
    }
}
