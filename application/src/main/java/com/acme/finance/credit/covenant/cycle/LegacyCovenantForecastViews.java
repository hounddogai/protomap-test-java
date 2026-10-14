package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCovenantForecastViews {
    private LegacyCovenantForecastViews() {}

    public static LegacyCovenantForecastView toLegacyCovenantForecastView(LegacyCovenantForecast item) {
        return new LegacyCovenantForecastView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getSequence()),
                item.getContactEmail(),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCovenantForecastView> toLegacyCovenantForecastViews(List<LegacyCovenantForecast> items) {
        List<LegacyCovenantForecastView> views = new ArrayList<>();
        for (LegacyCovenantForecast item : items) {
            views.add(toLegacyCovenantForecastView(item));
        }
        return views;
    }

    public static double sumLegacyCovenantForecastView(LegacyCovenantForecastView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedCost + (double) parsedSequence;
    }
}
