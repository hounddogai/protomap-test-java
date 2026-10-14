package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantForecastViews {
    private CovenantForecastViews() {}

    public static CovenantForecastView toCovenantForecastView(CovenantForecast item) {
        return new CovenantForecastView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Text.truncate(item.getDescription(), 40),
                Integer.toString(item.getStartsAt()),
                item.getExternalRef(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantForecastView> toCovenantForecastViews(List<CovenantForecast> items) {
        List<CovenantForecastView> views = new ArrayList<>();
        for (CovenantForecast item : items) {
            views.add(toCovenantForecastView(item));
        }
        return views;
    }

    public static double sumCovenantForecastView(CovenantForecastView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedStartsAt + (double) parsedTenorDays + (double) parsedSequence;
    }
}
