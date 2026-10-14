package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationBudgetViews {
    private AmortizationBudgetViews() {}

    public static AmortizationBudgetView toAmortizationBudgetView(AmortizationBudget item) {
        return new AmortizationBudgetView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCapacity()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationBudgetView> toAmortizationBudgetViews(List<AmortizationBudget> items) {
        List<AmortizationBudgetView> views = new ArrayList<>();
        for (AmortizationBudget item : items) {
            views.add(toAmortizationBudgetView(item));
        }
        return views;
    }

    public static double sumAmortizationBudgetView(AmortizationBudgetView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedExpiresAt + parsedMinimum + (double) parsedQuantity;
    }
}
