package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingRemeasurementPlanViews {
    private RollingRemeasurementPlanViews() {}

    public static RollingRemeasurementPlanView toRollingRemeasurementPlanView(RollingRemeasurementPlan item) {
        return new RollingRemeasurementPlanView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getGraceDays()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingRemeasurementPlanView> toRollingRemeasurementPlanViews(List<RollingRemeasurementPlan> items) {
        List<RollingRemeasurementPlanView> views = new ArrayList<>();
        for (RollingRemeasurementPlan item : items) {
            views.add(toRollingRemeasurementPlanView(item));
        }
        return views;
    }

    public static double sumRollingRemeasurementPlanView(RollingRemeasurementPlanView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedQuantity + parsedInterestRate + parsedTaxRate;
    }
}
