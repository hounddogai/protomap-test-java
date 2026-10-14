package com.acme.finance.taxops.filing.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingEstimateViews {
    private FilingEstimateViews() {}

    public static FilingEstimateView toFilingEstimateView(FilingEstimate item) {
        return new FilingEstimateView(
                item.getCode(),
                item.getName(),
                item.getReviewer(),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingEstimateView> toFilingEstimateViews(List<FilingEstimate> items) {
        List<FilingEstimateView> views = new ArrayList<>();
        for (FilingEstimate item : items) {
            views.add(toFilingEstimateView(item));
        }
        return views;
    }

    public static double sumFilingEstimateView(FilingEstimateView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedInterestRate;
    }
}
