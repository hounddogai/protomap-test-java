package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioVarianceViews {
    private ScenarioVarianceViews() {}

    public static ScenarioVarianceView toScenarioVarianceView(ScenarioVariance item) {
        return new ScenarioVarianceView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                item.getCategory(),
                Text.truncate(item.getNotes(), 80),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getGlAccount(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioVarianceView> toScenarioVarianceViews(List<ScenarioVariance> items) {
        List<ScenarioVarianceView> views = new ArrayList<>();
        for (ScenarioVariance item : items) {
            views.add(toScenarioVarianceView(item));
        }
        return views;
    }

    public static double sumScenarioVarianceView(ScenarioVarianceView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedQuantity + parsedTaxRate + (double) parsedEndsAt;
    }
}
