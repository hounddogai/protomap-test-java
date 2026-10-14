package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCapitalCallOverrideViews {
    private PendingCapitalCallOverrideViews() {}

    public static PendingCapitalCallOverrideView toPendingCapitalCallOverrideView(PendingCapitalCallOverride item) {
        return new PendingCapitalCallOverrideView(
                item.getCode(),
                item.getLabel(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getName(),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCapitalCallOverrideView> toPendingCapitalCallOverrideViews(List<PendingCapitalCallOverride> items) {
        List<PendingCapitalCallOverrideView> views = new ArrayList<>();
        for (PendingCapitalCallOverride item : items) {
            views.add(toPendingCapitalCallOverrideView(item));
        }
        return views;
    }

    public static double sumPendingCapitalCallOverrideView(PendingCapitalCallOverrideView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedWeight + parsedFxRate + parsedTaxRate;
    }
}
