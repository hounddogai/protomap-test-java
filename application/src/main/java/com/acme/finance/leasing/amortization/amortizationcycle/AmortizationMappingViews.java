package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationMappingViews {
    private AmortizationMappingViews() {}

    public static AmortizationMappingView toAmortizationMappingView(AmortizationMapping item) {
        return new AmortizationMappingView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationMappingView> toAmortizationMappingViews(List<AmortizationMapping> items) {
        List<AmortizationMappingView> views = new ArrayList<>();
        for (AmortizationMapping item : items) {
            views.add(toAmortizationMappingView(item));
        }
        return views;
    }

    public static double sumAmortizationMappingView(AmortizationMappingView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return (double) parsedDurationMinutes + parsedCeiling + (double) parsedPriority;
    }
}
