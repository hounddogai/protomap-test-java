package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledConsolidationAllocationViews {
    private ScheduledConsolidationAllocationViews() {}

    public static ScheduledConsolidationAllocationView toScheduledConsolidationAllocationView(ScheduledConsolidationAllocation item) {
        return new ScheduledConsolidationAllocationView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getChecksum(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledConsolidationAllocationView> toScheduledConsolidationAllocationViews(List<ScheduledConsolidationAllocation> items) {
        List<ScheduledConsolidationAllocationView> views = new ArrayList<>();
        for (ScheduledConsolidationAllocation item : items) {
            views.add(toScheduledConsolidationAllocationView(item));
        }
        return views;
    }

    public static double sumScheduledConsolidationAllocationView(ScheduledConsolidationAllocationView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedMaximum + parsedTaxRate + parsedRate;
    }
}
