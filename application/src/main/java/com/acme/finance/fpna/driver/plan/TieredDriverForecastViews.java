package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredDriverForecastViews {
    private TieredDriverForecastViews() {}

    public static TieredDriverForecastView toTieredDriverForecastView(TieredDriverForecast item) {
        return new TieredDriverForecastView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredDriverForecastView> toTieredDriverForecastViews(List<TieredDriverForecast> items) {
        List<TieredDriverForecastView> views = new ArrayList<>();
        for (TieredDriverForecast item : items) {
            views.add(toTieredDriverForecastView(item));
        }
        return views;
    }

    public static double sumTieredDriverForecastView(TieredDriverForecastView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedCost + parsedFxRate;
    }
}
