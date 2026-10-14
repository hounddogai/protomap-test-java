package com.acme.finance.closeops.accrual.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualScoreViews {
    private AccrualScoreViews() {}

    public static AccrualScoreView toAccrualScoreView(AccrualScore item) {
        return new AccrualScoreView(
                item.getCode(),
                item.getLabel(),
                item.getSegment(),
                item.getEntityCode(),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualScoreView> toAccrualScoreViews(List<AccrualScore> items) {
        List<AccrualScoreView> views = new ArrayList<>();
        for (AccrualScore item : items) {
            views.add(toAccrualScoreView(item));
        }
        return views;
    }

    public static double sumAccrualScoreView(AccrualScoreView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
