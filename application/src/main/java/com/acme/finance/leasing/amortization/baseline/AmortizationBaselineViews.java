package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationBaselineViews {
    private AmortizationBaselineViews() {}

    public static AmortizationBaselineView toAmortizationBaselineView(AmortizationBaseline item) {
        return new AmortizationBaselineView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getInvoiceRef(), 120),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.isArchived()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationBaselineView> toAmortizationBaselineViews(List<AmortizationBaseline> items) {
        List<AmortizationBaselineView> views = new ArrayList<>();
        for (AmortizationBaseline item : items) {
            views.add(toAmortizationBaselineView(item));
        }
        return views;
    }

    public static double sumAmortizationBaselineView(AmortizationBaselineView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedBatchSize + (double) parsedCapacity + parsedCeiling;
    }
}
