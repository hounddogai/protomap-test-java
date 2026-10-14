package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioRecordViews {
    private ScenarioRecordViews() {}

    public static ScenarioRecordView toScenarioRecordView(ScenarioRecord item) {
        return new ScenarioRecordView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getCostCenter(),
                Integer.toString(item.getAttempts()),
                item.getSummary(),
                Text.truncate(item.getReviewer(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioRecordView> toScenarioRecordViews(List<ScenarioRecord> items) {
        List<ScenarioRecordView> views = new ArrayList<>();
        for (ScenarioRecord item : items) {
            views.add(toScenarioRecordView(item));
        }
        return views;
    }

    public static double sumScenarioRecordView(ScenarioRecordView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedScore + (double) parsedAttempts + parsedCost;
    }
}
