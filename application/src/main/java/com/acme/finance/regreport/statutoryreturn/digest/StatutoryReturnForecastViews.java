package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnForecastViews {
    private StatutoryReturnForecastViews() {}

    public static StatutoryReturnForecastView toStatutoryReturnForecastView(StatutoryReturnForecast item) {
        return new StatutoryReturnForecastView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getFiscalPeriod(), 120),
                Text.truncate(item.getChecksum(), 64),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnForecastView> toStatutoryReturnForecastViews(List<StatutoryReturnForecast> items) {
        List<StatutoryReturnForecastView> views = new ArrayList<>();
        for (StatutoryReturnForecast item : items) {
            views.add(toStatutoryReturnForecastView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnForecastView(StatutoryReturnForecastView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedExpiresAt + (double) parsedWindowDays + parsedDiscount;
    }
}
