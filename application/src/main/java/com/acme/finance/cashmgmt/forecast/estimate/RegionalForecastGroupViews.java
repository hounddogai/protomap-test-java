package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalForecastGroupViews {
    private RegionalForecastGroupViews() {}

    public static RegionalForecastGroupView toRegionalForecastGroupView(RegionalForecastGroup item) {
        return new RegionalForecastGroupView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getDurationMinutes()),
                item.getLocale(),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalForecastGroupView> toRegionalForecastGroupViews(List<RegionalForecastGroup> items) {
        List<RegionalForecastGroupView> views = new ArrayList<>();
        for (RegionalForecastGroup item : items) {
            views.add(toRegionalForecastGroupView(item));
        }
        return views;
    }

    public static double sumRegionalForecastGroupView(RegionalForecastGroupView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return (double) parsedDurationMinutes;
    }
}
