package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioPlanViews {
    private ScenarioPlanViews() {}

    public static ScenarioPlanView toScenarioPlanView(ScenarioPlan item) {
        return new ScenarioPlanView(
                item.getCode(),
                item.getName(),
                item.getCountry(),
                Integer.toString(item.getCreatedAt()),
                item.getTimezone(),
                Integer.toString(item.getSequence()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioPlanView> toScenarioPlanViews(List<ScenarioPlan> items) {
        List<ScenarioPlanView> views = new ArrayList<>();
        for (ScenarioPlan item : items) {
            views.add(toScenarioPlanView(item));
        }
        return views;
    }

    public static double sumScenarioPlanView(ScenarioPlanView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedCreatedAt + (double) parsedSequence + parsedMinimum;
    }
}
