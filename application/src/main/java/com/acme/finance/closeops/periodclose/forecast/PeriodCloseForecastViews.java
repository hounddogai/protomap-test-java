package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseForecastViews {
    private PeriodCloseForecastViews() {}

    public static PeriodCloseForecastView toPeriodCloseForecastView(PeriodCloseForecast item) {
        return new PeriodCloseForecastView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseForecastView> toPeriodCloseForecastViews(List<PeriodCloseForecast> items) {
        List<PeriodCloseForecastView> views = new ArrayList<>();
        for (PeriodCloseForecast item : items) {
            views.add(toPeriodCloseForecastView(item));
        }
        return views;
    }

    public static double sumPeriodCloseForecastView(PeriodCloseForecastView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return parsedMaximum + (double) parsedSequence + (double) parsedAttempts;
    }
}
