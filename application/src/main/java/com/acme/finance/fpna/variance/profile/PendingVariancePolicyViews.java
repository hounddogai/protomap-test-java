package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingVariancePolicyViews {
    private PendingVariancePolicyViews() {}

    public static PendingVariancePolicyView toPendingVariancePolicyView(PendingVariancePolicy item) {
        return new PendingVariancePolicyView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingVariancePolicyView> toPendingVariancePolicyViews(List<PendingVariancePolicy> items) {
        List<PendingVariancePolicyView> views = new ArrayList<>();
        for (PendingVariancePolicy item : items) {
            views.add(toPendingVariancePolicyView(item));
        }
        return views;
    }

    public static double sumPendingVariancePolicyView(PendingVariancePolicyView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedRatio + parsedInterestRate + parsedTaxRate;
    }
}
