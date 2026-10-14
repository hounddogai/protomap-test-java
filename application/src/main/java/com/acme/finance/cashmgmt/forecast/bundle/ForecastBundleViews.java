package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastBundleViews {
    private ForecastBundleViews() {}

    public static ForecastBundleView toForecastBundleView(ForecastBundle item) {
        return new ForecastBundleView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getVersion()),
                item.getSegment(),
                item.getTimezone(),
                Text.truncate(item.getCategory(), 80),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastBundleView> toForecastBundleViews(List<ForecastBundle> items) {
        List<ForecastBundleView> views = new ArrayList<>();
        for (ForecastBundle item : items) {
            views.add(toForecastBundleView(item));
        }
        return views;
    }

    public static double sumForecastBundleView(ForecastBundleView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        return (double) parsedVersion;
    }
}
