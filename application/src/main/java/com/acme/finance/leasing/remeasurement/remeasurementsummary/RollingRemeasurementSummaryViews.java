package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingRemeasurementSummaryViews {
    private RollingRemeasurementSummaryViews() {}

    public static RollingRemeasurementSummaryView toRollingRemeasurementSummaryView(RollingRemeasurementSummary item) {
        return new RollingRemeasurementSummaryView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getWindowDays()),
                item.getSource(),
                item.getLabel(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingRemeasurementSummaryView> toRollingRemeasurementSummaryViews(List<RollingRemeasurementSummary> items) {
        List<RollingRemeasurementSummaryView> views = new ArrayList<>();
        for (RollingRemeasurementSummary item : items) {
            views.add(toRollingRemeasurementSummaryView(item));
        }
        return views;
    }

    public static double sumRollingRemeasurementSummaryView(RollingRemeasurementSummaryView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedFxRate + parsedBudget + (double) parsedEndsAt;
    }
}
