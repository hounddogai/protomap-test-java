package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioClaimViews {
    private ScenarioClaimViews() {}

    public static ScenarioClaimView toScenarioClaimView(ScenarioClaim item) {
        return new ScenarioClaimView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioClaimView> toScenarioClaimViews(List<ScenarioClaim> items) {
        List<ScenarioClaimView> views = new ArrayList<>();
        for (ScenarioClaim item : items) {
            views.add(toScenarioClaimView(item));
        }
        return views;
    }

    public static double sumScenarioClaimView(ScenarioClaimView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return (double) parsedQuantity + parsedExposure;
    }
}
