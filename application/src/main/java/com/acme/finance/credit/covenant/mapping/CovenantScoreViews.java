package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantScoreViews {
    private CovenantScoreViews() {}

    public static CovenantScoreView toCovenantScoreView(CovenantScore item) {
        return new CovenantScoreView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantScoreView> toCovenantScoreViews(List<CovenantScore> items) {
        List<CovenantScoreView> views = new ArrayList<>();
        for (CovenantScore item : items) {
            views.add(toCovenantScoreView(item));
        }
        return views;
    }

    public static double sumCovenantScoreView(CovenantScoreView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedFxRate + (double) parsedEndsAt + (double) parsedBatchSize;
    }
}
