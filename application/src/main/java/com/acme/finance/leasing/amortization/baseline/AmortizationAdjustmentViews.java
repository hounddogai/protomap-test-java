package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationAdjustmentViews {
    private AmortizationAdjustmentViews() {}

    public static AmortizationAdjustmentView toAmortizationAdjustmentView(AmortizationAdjustment item) {
        return new AmortizationAdjustmentView(
                item.getCode(),
                item.getLabel(),
                item.getCategory(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSource(),
                Integer.toString(item.getLimit()),
                item.getExternalRef(),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationAdjustmentView> toAmortizationAdjustmentViews(List<AmortizationAdjustment> items) {
        List<AmortizationAdjustmentView> views = new ArrayList<>();
        for (AmortizationAdjustment item : items) {
            views.add(toAmortizationAdjustmentView(item));
        }
        return views;
    }

    public static double sumAmortizationAdjustmentView(AmortizationAdjustmentView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedExpiresAt + parsedCeiling + parsedTaxRate;
    }
}
