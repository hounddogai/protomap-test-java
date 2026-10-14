package com.acme.finance.taxops.taxreturn.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnSummaryViews {
    private TaxReturnSummaryViews() {}

    public static TaxReturnSummaryView toTaxReturnSummaryView(TaxReturnSummary item) {
        return new TaxReturnSummaryView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getLimit()),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnSummaryView> toTaxReturnSummaryViews(List<TaxReturnSummary> items) {
        List<TaxReturnSummaryView> views = new ArrayList<>();
        for (TaxReturnSummary item : items) {
            views.add(toTaxReturnSummaryView(item));
        }
        return views;
    }

    public static double sumTaxReturnSummaryView(TaxReturnSummaryView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedBudget + (double) parsedDurationMinutes + (double) parsedExpiresAt;
    }
}
