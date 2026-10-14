package com.acme.finance.leasing.amortization.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientAmortizationSummaryViews {
    private LenientAmortizationSummaryViews() {}

    public static LenientAmortizationSummaryView toLenientAmortizationSummaryView(LenientAmortizationSummary item) {
        return new LenientAmortizationSummaryView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientAmortizationSummaryView> toLenientAmortizationSummaryViews(List<LenientAmortizationSummary> items) {
        List<LenientAmortizationSummaryView> views = new ArrayList<>();
        for (LenientAmortizationSummary item : items) {
            views.add(toLenientAmortizationSummaryView(item));
        }
        return views;
    }

    public static double sumLenientAmortizationSummaryView(LenientAmortizationSummaryView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return parsedRate + parsedMinimum + (double) parsedRevision;
    }
}
