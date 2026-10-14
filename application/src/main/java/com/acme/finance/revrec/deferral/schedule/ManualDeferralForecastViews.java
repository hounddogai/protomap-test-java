package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualDeferralForecastViews {
    private ManualDeferralForecastViews() {}

    public static ManualDeferralForecastView toManualDeferralForecastView(ManualDeferralForecast item) {
        return new ManualDeferralForecastView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getStartsAt()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualDeferralForecastView> toManualDeferralForecastViews(List<ManualDeferralForecast> items) {
        List<ManualDeferralForecastView> views = new ArrayList<>();
        for (ManualDeferralForecast item : items) {
            views.add(toManualDeferralForecastView(item));
        }
        return views;
    }

    public static double sumManualDeferralForecastView(ManualDeferralForecastView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedTenorDays + parsedFxRate + (double) parsedStartsAt;
    }
}
