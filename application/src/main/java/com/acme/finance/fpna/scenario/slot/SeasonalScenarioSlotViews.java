package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalScenarioSlotViews {
    private SeasonalScenarioSlotViews() {}

    public static SeasonalScenarioSlotView toSeasonalScenarioSlotView(SeasonalScenarioSlot item) {
        return new SeasonalScenarioSlotView(
                item.getCode(),
                item.getTitle(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getEntityCode(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalScenarioSlotView> toSeasonalScenarioSlotViews(List<SeasonalScenarioSlot> items) {
        List<SeasonalScenarioSlotView> views = new ArrayList<>();
        for (SeasonalScenarioSlot item : items) {
            views.add(toSeasonalScenarioSlotView(item));
        }
        return views;
    }

    public static double sumSeasonalScenarioSlotView(SeasonalScenarioSlotView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedExposure + parsedAmount + parsedMinimum;
    }
}
