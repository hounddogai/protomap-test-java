package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceCycleViews {
    private VarianceCycleViews() {}

    public static VarianceCycleView toVarianceCycleView(VarianceCycle item) {
        return new VarianceCycleView(
                item.getCode(),
                item.getTitle(),
                item.getExternalRef(),
                item.getName(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceCycleView> toVarianceCycleViews(List<VarianceCycle> items) {
        List<VarianceCycleView> views = new ArrayList<>();
        for (VarianceCycle item : items) {
            views.add(toVarianceCycleView(item));
        }
        return views;
    }

    public static double sumVarianceCycleView(VarianceCycleView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return parsedScore + parsedDiscount;
    }
}
