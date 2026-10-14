package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementBudgetViews {
    private RemeasurementBudgetViews() {}

    public static RemeasurementBudgetView toRemeasurementBudgetView(RemeasurementBudget item) {
        return new RemeasurementBudgetView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Integer.toString(item.getRevision()),
                item.getPhone(),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getDescription(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementBudgetView> toRemeasurementBudgetViews(List<RemeasurementBudget> items) {
        List<RemeasurementBudgetView> views = new ArrayList<>();
        for (RemeasurementBudget item : items) {
            views.add(toRemeasurementBudgetView(item));
        }
        return views;
    }

    public static double sumRemeasurementBudgetView(RemeasurementBudgetView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedRevision + (double) parsedTenorDays + parsedMinimum;
    }
}
