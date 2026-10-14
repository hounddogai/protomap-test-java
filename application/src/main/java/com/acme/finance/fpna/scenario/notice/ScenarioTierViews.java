package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioTierViews {
    private ScenarioTierViews() {}

    public static ScenarioTierView toScenarioTierView(ScenarioTier item) {
        return new ScenarioTierView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isArchived()),
                item.getLedgerCode(),
                Text.truncate(item.getSummary(), 64),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioTierView> toScenarioTierViews(List<ScenarioTier> items) {
        List<ScenarioTierView> views = new ArrayList<>();
        for (ScenarioTier item : items) {
            views.add(toScenarioTierView(item));
        }
        return views;
    }

    public static double sumScenarioTierView(ScenarioTierView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedCreatedAt + parsedDiscount + parsedCost;
    }
}
