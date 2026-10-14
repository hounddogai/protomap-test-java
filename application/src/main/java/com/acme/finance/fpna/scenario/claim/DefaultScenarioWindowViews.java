package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultScenarioWindowViews {
    private DefaultScenarioWindowViews() {}

    public static DefaultScenarioWindowView toDefaultScenarioWindowView(DefaultScenarioWindow item) {
        return new DefaultScenarioWindowView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isVisible()),
                item.getSource(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultScenarioWindowView> toDefaultScenarioWindowViews(List<DefaultScenarioWindow> items) {
        List<DefaultScenarioWindowView> views = new ArrayList<>();
        for (DefaultScenarioWindow item : items) {
            views.add(toDefaultScenarioWindowView(item));
        }
        return views;
    }

    public static double sumDefaultScenarioWindowView(DefaultScenarioWindowView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedPriority + parsedTaxRate + (double) parsedAttempts;
    }
}
