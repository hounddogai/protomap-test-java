package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastScoreViews {
    private ForecastScoreViews() {}

    public static ForecastScoreView toForecastScoreView(ForecastScore item) {
        return new ForecastScoreView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getStartsAt()),
                item.getFiscalPeriod(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getSummary(),
                item.getReviewer(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getGlAccount(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastScoreView> toForecastScoreViews(List<ForecastScore> items) {
        List<ForecastScoreView> views = new ArrayList<>();
        for (ForecastScore item : items) {
            views.add(toForecastScoreView(item));
        }
        return views;
    }

    public static double sumForecastScoreView(ForecastScoreView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        return (double) parsedStartsAt + parsedCeiling + (double) parsedWindowDays;
    }
}
