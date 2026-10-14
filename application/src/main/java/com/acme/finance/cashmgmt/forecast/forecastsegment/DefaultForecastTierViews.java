package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultForecastTierViews {
    private DefaultForecastTierViews() {}

    public static DefaultForecastTierView toDefaultForecastTierView(DefaultForecastTier item) {
        return new DefaultForecastTierView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultForecastTierView> toDefaultForecastTierViews(List<DefaultForecastTier> items) {
        List<DefaultForecastTierView> views = new ArrayList<>();
        for (DefaultForecastTier item : items) {
            views.add(toDefaultForecastTierView(item));
        }
        return views;
    }

    public static double sumDefaultForecastTierView(DefaultForecastTierView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedPrincipal + (double) parsedQuantity;
    }
}
