package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseDigestViews {
    private PeriodCloseDigestViews() {}

    public static PeriodCloseDigestView toPeriodCloseDigestView(PeriodCloseDigest item) {
        return new PeriodCloseDigestView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseDigestView> toPeriodCloseDigestViews(List<PeriodCloseDigest> items) {
        List<PeriodCloseDigestView> views = new ArrayList<>();
        for (PeriodCloseDigest item : items) {
            views.add(toPeriodCloseDigestView(item));
        }
        return views;
    }

    public static double sumPeriodCloseDigestView(PeriodCloseDigestView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedAttempts + parsedPrincipal + parsedWeight;
    }
}
