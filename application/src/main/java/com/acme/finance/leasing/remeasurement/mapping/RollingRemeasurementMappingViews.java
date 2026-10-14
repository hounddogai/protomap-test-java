package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingRemeasurementMappingViews {
    private RollingRemeasurementMappingViews() {}

    public static RollingRemeasurementMappingView toRollingRemeasurementMappingView(RollingRemeasurementMapping item) {
        return new RollingRemeasurementMappingView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getChecksum(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingRemeasurementMappingView> toRollingRemeasurementMappingViews(List<RollingRemeasurementMapping> items) {
        List<RollingRemeasurementMappingView> views = new ArrayList<>();
        for (RollingRemeasurementMapping item : items) {
            views.add(toRollingRemeasurementMappingView(item));
        }
        return views;
    }

    public static double sumRollingRemeasurementMappingView(RollingRemeasurementMappingView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedScore + (double) parsedCreatedAt + parsedTaxRate;
    }
}
