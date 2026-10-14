package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioMappingViews {
    private ScenarioMappingViews() {}

    public static ScenarioMappingView toScenarioMappingView(ScenarioMapping item) {
        return new ScenarioMappingView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getCounterparty(), 80),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioMappingView> toScenarioMappingViews(List<ScenarioMapping> items) {
        List<ScenarioMappingView> views = new ArrayList<>();
        for (ScenarioMapping item : items) {
            views.add(toScenarioMappingView(item));
        }
        return views;
    }

    public static double sumScenarioMappingView(ScenarioMappingView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedAttempts + (double) parsedRetries + (double) parsedExpiresAt;
    }
}
