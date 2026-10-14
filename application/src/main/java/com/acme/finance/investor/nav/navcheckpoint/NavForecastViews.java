package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavForecastViews {
    private NavForecastViews() {}

    public static NavForecastView toNavForecastView(NavForecast item) {
        return new NavForecastView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Integer.toString(item.getWindowDays()),
                item.getGlAccount(),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getCurrency(), 80),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getDescription(), 120),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavForecastView> toNavForecastViews(List<NavForecast> items) {
        List<NavForecastView> views = new ArrayList<>();
        for (NavForecast item : items) {
            views.add(toNavForecastView(item));
        }
        return views;
    }

    public static double sumNavForecastView(NavForecastView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedWindowDays + (double) parsedRevision + (double) parsedVersion;
    }
}
