package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackCapitalCallScoreViews {
    private FallbackCapitalCallScoreViews() {}

    public static FallbackCapitalCallScoreView toFallbackCapitalCallScoreView(FallbackCapitalCallScore item) {
        return new FallbackCapitalCallScoreView(
                item.getCode(),
                item.getLabel(),
                item.getSummary(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackCapitalCallScoreView> toFallbackCapitalCallScoreViews(List<FallbackCapitalCallScore> items) {
        List<FallbackCapitalCallScoreView> views = new ArrayList<>();
        for (FallbackCapitalCallScore item : items) {
            views.add(toFallbackCapitalCallScoreView(item));
        }
        return views;
    }

    public static double sumFallbackCapitalCallScoreView(FallbackCapitalCallScoreView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
