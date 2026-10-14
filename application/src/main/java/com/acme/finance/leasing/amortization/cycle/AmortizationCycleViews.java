package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationCycleViews {
    private AmortizationCycleViews() {}

    public static AmortizationCycleView toAmortizationCycleView(AmortizationCycle item) {
        return new AmortizationCycleView(
                item.getCode(),
                item.getName(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationCycleView> toAmortizationCycleViews(List<AmortizationCycle> items) {
        List<AmortizationCycleView> views = new ArrayList<>();
        for (AmortizationCycle item : items) {
            views.add(toAmortizationCycleView(item));
        }
        return views;
    }

    public static double sumAmortizationCycleView(AmortizationCycleView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedLimit = Integer.parseInt(view.limitText());
        return parsedCost + (double) parsedExpiresAt + (double) parsedLimit;
    }
}
