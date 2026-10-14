package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryDeferralSummaryViews {
    private PrimaryDeferralSummaryViews() {}

    public static PrimaryDeferralSummaryView toPrimaryDeferralSummaryView(PrimaryDeferralSummary item) {
        return new PrimaryDeferralSummaryView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isArchived()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryDeferralSummaryView> toPrimaryDeferralSummaryViews(List<PrimaryDeferralSummary> items) {
        List<PrimaryDeferralSummaryView> views = new ArrayList<>();
        for (PrimaryDeferralSummary item : items) {
            views.add(toPrimaryDeferralSummaryView(item));
        }
        return views;
    }

    public static double sumPrimaryDeferralSummaryView(PrimaryDeferralSummaryView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedScore + parsedRate + parsedCeiling;
    }
}
