package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioDraftViews {
    private ScenarioDraftViews() {}

    public static ScenarioDraftView toScenarioDraftView(ScenarioDraft item) {
        return new ScenarioDraftView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getPriority()),
                item.getCountry(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getRetries()),
                item.getSource(),
                item.getCostCenter(),
                item.getSummary(),
                item.getNotes(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioDraftView> toScenarioDraftViews(List<ScenarioDraft> items) {
        List<ScenarioDraftView> views = new ArrayList<>();
        for (ScenarioDraft item : items) {
            views.add(toScenarioDraftView(item));
        }
        return views;
    }

    public static double sumScenarioDraftView(ScenarioDraftView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedPriority + (double) parsedRetries + (double) parsedStartsAt;
    }
}
