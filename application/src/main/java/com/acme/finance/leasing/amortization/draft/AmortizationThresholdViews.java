package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationThresholdViews {
    private AmortizationThresholdViews() {}

    public static AmortizationThresholdView toAmortizationThresholdView(AmortizationThreshold item) {
        return new AmortizationThresholdView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getChecksum(),
                Integer.toString(item.getCapacity()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationThresholdView> toAmortizationThresholdViews(List<AmortizationThreshold> items) {
        List<AmortizationThresholdView> views = new ArrayList<>();
        for (AmortizationThreshold item : items) {
            views.add(toAmortizationThresholdView(item));
        }
        return views;
    }

    public static double sumAmortizationThresholdView(AmortizationThresholdView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedQuantity + parsedBudget + (double) parsedCapacity;
    }
}
