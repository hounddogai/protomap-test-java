package com.acme.finance.taxops.filing.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingBaselineViews {
    private FilingBaselineViews() {}

    public static FilingBaselineView toFilingBaselineView(FilingBaseline item) {
        return new FilingBaselineView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getSegment(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getLimit()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingBaselineView> toFilingBaselineViews(List<FilingBaseline> items) {
        List<FilingBaselineView> views = new ArrayList<>();
        for (FilingBaseline item : items) {
            views.add(toFilingBaselineView(item));
        }
        return views;
    }

    public static double sumFilingBaselineView(FilingBaselineView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedInterestRate + (double) parsedRevision + (double) parsedLimit;
    }
}
