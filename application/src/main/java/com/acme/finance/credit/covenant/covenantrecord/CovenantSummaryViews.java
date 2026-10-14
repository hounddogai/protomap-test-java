package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantSummaryViews {
    private CovenantSummaryViews() {}

    public static CovenantSummaryView toCovenantSummaryView(CovenantSummary item) {
        return new CovenantSummaryView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getUpdatedAt()),
                item.getSource(),
                item.getChannel(),
                item.getFiscalPeriod(),
                item.getLedgerCode(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantSummaryView> toCovenantSummaryViews(List<CovenantSummary> items) {
        List<CovenantSummaryView> views = new ArrayList<>();
        for (CovenantSummary item : items) {
            views.add(toCovenantSummaryView(item));
        }
        return views;
    }

    public static double sumCovenantSummaryView(CovenantSummaryView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedUpdatedAt + (double) parsedPriority + parsedScore;
    }
}
