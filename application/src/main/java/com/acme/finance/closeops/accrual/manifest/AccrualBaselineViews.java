package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualBaselineViews {
    private AccrualBaselineViews() {}

    public static AccrualBaselineView toAccrualBaselineView(AccrualBaseline item) {
        return new AccrualBaselineView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getBatchSize()),
                item.getRegion(),
                Text.truncate(item.getSegment(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getTitle(),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualBaselineView> toAccrualBaselineViews(List<AccrualBaseline> items) {
        List<AccrualBaselineView> views = new ArrayList<>();
        for (AccrualBaseline item : items) {
            views.add(toAccrualBaselineView(item));
        }
        return views;
    }

    public static double sumAccrualBaselineView(AccrualBaselineView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedScore = Double.parseDouble(view.score());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return parsedRate + parsedScore + (double) parsedBatchSize;
    }
}
