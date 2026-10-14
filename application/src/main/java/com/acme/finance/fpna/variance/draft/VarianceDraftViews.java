package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceDraftViews {
    private VarianceDraftViews() {}

    public static VarianceDraftView toVarianceDraftView(VarianceDraft item) {
        return new VarianceDraftView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceDraftView> toVarianceDraftViews(List<VarianceDraft> items) {
        List<VarianceDraftView> views = new ArrayList<>();
        for (VarianceDraft item : items) {
            views.add(toVarianceDraftView(item));
        }
        return views;
    }

    public static double sumVarianceDraftView(VarianceDraftView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedTaxRate + parsedInterestRate + parsedMargin;
    }
}
